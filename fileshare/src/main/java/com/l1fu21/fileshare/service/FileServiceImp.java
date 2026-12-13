package com.l1fu21.fileshare.service;

import com.l1fu21.fileshare.dto.*;
import com.l1fu21.fileshare.entity.FileItem;
import com.l1fu21.fileshare.entity.FileShare;
import com.l1fu21.fileshare.entity.User;
import com.l1fu21.fileshare.repository.*;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;

@Service
public class FileServiceImp implements FileService {

    private static final long MAX_FILE_SIZE_BYTES = 100L * 1024 * 1024; // 100 MB

    private final FileItemRepository fileItemRepository;
    private final FileShareRepository fileShareRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;

    public FileServiceImp(FileItemRepository fileItemRepository,
                          FileShareRepository fileShareRepository,
                          UserRepository userRepository,
                          UserService userService,
                          ModelMapper modelMapper) {
        this.fileItemRepository = fileItemRepository;
        this.fileShareRepository = fileShareRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FileDTO> listMyFiles() {
        User currentUser = this.userService.getCurrentUserEntity();
        return this.fileItemRepository.findSummariesByOwnerId(currentUser.getId())
                .stream()
                .map(this::toFileDTO)
                .toList();
    }

    @Override
    @Transactional
    public FileDTO uploadFile(MultipartFile multipartFile, String title, String description) {
        User currentUser = this.userService.getCurrentUserEntity();

        if (multipartFile == null || multipartFile.isEmpty()) {
            throw new BadRequestException("Kérlek válassz ki egy fájlt a feltöltéshez.");
        }
        if (multipartFile.getSize() > MAX_FILE_SIZE_BYTES) {
            throw new BadRequestException("A fájl mérete meghaladja a megengedett 100 MB-ot.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new BadRequestException("A fájl cím mezeje nem lehet üres.");
        }

        String cleanTitle = title.trim();
        if (cleanTitle.length() > 150) {
            throw new BadRequestException("A cím legfeljebb 150 karakter hosszú lehet.");
        }

        String cleanDescription = (description != null && !description.trim().isEmpty())
                ? description.trim()
                : null;

        String rawOriginal = multipartFile.getOriginalFilename();
        String baseOriginal = (rawOriginal != null && !rawOriginal.isBlank())
                ? Paths.get(rawOriginal).getFileName().toString()
                : "feltoltott_fajl";

        String extractedName;
        String extractedExt;
        int lastDot = baseOriginal.lastIndexOf('.');
        if (lastDot > 0 && lastDot < baseOriginal.length() - 1) {
            extractedName = baseOriginal.substring(0, lastDot);
            extractedExt = baseOriginal.substring(lastDot + 1).toLowerCase();
        } else {
            extractedName = baseOriginal;
            extractedExt = "";
        }

        String contentType = (multipartFile.getContentType() != null && !multipartFile.getContentType().isBlank())
                ? multipartFile.getContentType()
                : "application/octet-stream";

        byte[] contentBytes;
        try {
            contentBytes = multipartFile.getBytes();
        } catch (IOException e) {
            throw new BadRequestException("Nem sikerült beolvasni a fájl tartalmát.");
        }

        FileItem item = new FileItem(
                cleanTitle,
                cleanDescription,
                extractedName,
                extractedExt,
                contentType,
                multipartFile.getSize(),
                contentBytes,
                currentUser
        );

        FileItem saved = this.fileItemRepository.save(item);
        FileDTO dto = this.modelMapper.map(saved, FileDTO.class);
        dto.setSharedWith(List.of());
        return dto;
    }

    @Override
    @Transactional
    public FileDTO updateFileMetadata(Long fileId, SaveFileDTO dto) {
        User currentUser = this.userService.getCurrentUserEntity();
        FileItem file = this.getFile(fileId);

        if (!file.getOwner().getId().equals(currentUser.getId())) {
            throw new ForbiddenException("Csak a saját fájlodat módosíthatod.");
        }

        file.setTitle(dto.getTitle().trim());
        file.setDescription(dto.getDescription() != null && !dto.getDescription().trim().isEmpty()
                ? dto.getDescription().trim()
                : null);

        FileItem saved = this.fileItemRepository.save(file);
        FileDTO response = this.modelMapper.map(saved, FileDTO.class);
        response.setSharedWith(this.getSharedUserDTOs(saved.getId()));
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public FileDownloadDTO getFileForDownload(Long fileId) {
        User currentUser = this.userService.getCurrentUserEntity();
        FileItem file = this.getFile(fileId);

        boolean isOwner = file.getOwner().getId().equals(currentUser.getId());
        boolean isShared = this.fileShareRepository.existsByFileAndSharedWith(file, currentUser);
        boolean isAdmin = currentUser.isAdmin();

        if (!isOwner && !isShared && !isAdmin) {
            throw new ForbiddenException("Nincs jogosultságod ennek a fájlnak a letöltéséhez.");
        }

        byte[] bytes = file.getContent();
        if (bytes == null) {
            throw new NotFoundException("A fájl tartalma nem érhető el.");
        }

        String downloadFilename = (file.getExtension() != null && !file.getExtension().isEmpty())
                ? file.getFileName() + "." + file.getExtension()
                : file.getFileName();

        return new FileDownloadDTO(downloadFilename, file.getContentType(), bytes);
    }

    @Override
    @Transactional
    public void deleteMyFile(Long fileId) {
        User currentUser = this.userService.getCurrentUserEntity();
        FileItem file = this.getFile(fileId);

        if (!file.getOwner().getId().equals(currentUser.getId())) {
            throw new ForbiddenException("Csak a saját fájlodat törölheted.");
        }

        this.fileShareRepository.deleteAllByFile(file);
        this.fileItemRepository.delete(file);
    }

    @Override
    @Transactional
    public void shareFile(Long fileId, String targetUsername) {
        User currentUser = this.userService.getCurrentUserEntity();
        FileItem file = this.getFile(fileId);

        if (!file.getOwner().getId().equals(currentUser.getId())) {
            throw new ForbiddenException("Csak a saját fájlodat oszthatod meg.");
        }

        User targetUser = this.userRepository.findByUsername(targetUsername.trim())
                .orElseThrow(() -> new NotFoundException("A megadott felhasználó nem létezik: " + targetUsername));

        if (targetUser.getId().equals(currentUser.getId())) {
            throw new BadRequestException("Saját magaddal nem oszthatsz meg fájlt.");
        }

        if (this.fileShareRepository.existsByFileAndSharedWith(file, targetUser)) {
            throw new ConflictException("Ez a fájl már meg van osztva ezzel a felhasználóval.");
        }

        this.fileShareRepository.save(new FileShare(file, targetUser));
    }

    @Override
    @Transactional
    public void revokeShare(Long fileId, Long targetUserId) {
        User currentUser = this.userService.getCurrentUserEntity();
        FileItem file = this.getFile(fileId);

        if (!file.getOwner().getId().equals(currentUser.getId())) {
            throw new ForbiddenException("Nincs jogosultságod a megosztás visszavonásához.");
        }

        User targetUser = this.userRepository.findById(targetUserId)
                .orElseThrow(() -> new NotFoundException("A célfelhasználó nem található."));

        FileShare share = this.fileShareRepository.findByFileAndSharedWith(file, targetUser)
                .orElseThrow(() -> new NotFoundException("A megosztás nem található."));

        this.fileShareRepository.delete(share);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SharedFileDTO> listFilesSharedWithMe() {
        User currentUser = this.userService.getCurrentUserEntity();
        return this.fileShareRepository.findSharedSummariesForUser(currentUser.getId())
                .stream()
                .map(item -> this.modelMapper.map(item, SharedFileDTO.class))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdminFileDTO> searchAllFilesForAdmin(String fileName, String username) {
        String cleanFileName = fileName != null ? fileName.trim() : "";
        String cleanUsername = username != null ? username.trim() : "";

        return this.fileItemRepository.searchAllFileSummaries(cleanFileName, cleanUsername)
                .stream()
                .map(this::toAdminFileDTO)
                .toList();
    }

    @Override
    @Transactional
    public void deleteFile(Long fileId) {
        FileItem file = this.getFile(fileId);
        this.fileShareRepository.deleteAllByFile(file);
        this.fileItemRepository.delete(file);
    }

    private FileItem getFile(Long id) {
        return this.fileItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("A fájl nem található: " + id));
    }

    private List<FileDTO.SharedUserDTO> getSharedUserDTOs(Long fileId) {
        return this.fileShareRepository.findAllByFileId(fileId)
                .stream()
                .map(share -> new FileDTO.SharedUserDTO(
                        share.getSharedWith().getId(),
                        share.getSharedWith().getUsername()
                ))
                .toList();
    }

    private FileDTO toFileDTO(FileSummaryProjection projection) {
        FileDTO dto = this.modelMapper.map(projection, FileDTO.class);
        dto.setSharedWith(this.getSharedUserDTOs(projection.getId()));
        return dto;
    }

    private AdminFileDTO toAdminFileDTO(FileSummaryProjection projection) {
        AdminFileDTO dto = this.modelMapper.map(projection, AdminFileDTO.class);
        List<String> sharedUsernames = this.fileShareRepository.findAllByFileId(projection.getId())
                .stream()
                .map(share -> share.getSharedWith().getUsername())
                .toList();
        dto.setSharedWithUsernames(sharedUsernames);
        return dto;
    }
}
