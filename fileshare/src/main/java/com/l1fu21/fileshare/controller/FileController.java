package com.l1fu21.fileshare.controller;

import com.l1fu21.fileshare.dto.*;
import com.l1fu21.fileshare.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Fájlok kezelése", description = "Fájlokkal kapcsolatos kezelőfelület")
public class FileController {

    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @GetMapping
    @Operation(summary = "Saját fájlok listázása", description = "Visszaadja a bejelentkezett felhasználó saját feltöltött fájljait.")
    public List<FileDTO> listMyFiles() {
        return this.fileService.listMyFiles();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Fájl feltöltése", description = "Új fájl feltöltése címmel és opcionális leírással.")
    public FileDTO uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description) {
        return this.fileService.uploadFile(file, title, description);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Fájl adatainak módosítása", description = "A fájl címének és leírásának frissítése.")
    public FileDTO editFile(@PathVariable Long id, @Valid @RequestBody SaveFileDTO dto) {
        return this.fileService.updateFileMetadata(id, dto);
    }

    @GetMapping("/{id}/download")
    @Operation(summary = "Fájl letöltése", description = "Letölti a fájl bináris tartalmát.")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long id) {
        FileDownloadDTO data = this.fileService.getFileForDownload(id);

        MediaType mediaType;
        try {
            mediaType = MediaType.parseMediaType(data.getContentType());
        } catch (Exception e) {
            mediaType = MediaType.APPLICATION_OCTET_STREAM;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(mediaType);
        headers.setContentLength(data.getContent().length);
        headers.setContentDisposition(
                ContentDisposition.attachment()
                        .filename(data.getDownloadFilename(), StandardCharsets.UTF_8)
                        .build()
        );

        return new ResponseEntity<>(data.getContent(), headers, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Fájl törlése", description = "Saját fájl törlése azonosító alapján.")
    public void deleteFile(@PathVariable Long id) {
        this.fileService.deleteMyFile(id);
    }

    @PostMapping("/{fileId}/share")
    @Operation(summary = "Fájl megosztása", description = "Megosztja a fájlt egy másik felhasználóval.")
    public void shareFile(@PathVariable Long fileId, @Valid @RequestBody ShareRequestDTO dto) {
        this.fileService.shareFile(fileId, dto.getUsername());
    }

    @DeleteMapping("/{fileId}/share/{targetUserId}")
    @Operation(summary = "Megosztás visszavonása", description = "Megszünteti a fájl megosztását a megadott felhasználóval.")
    public void revokeShare(@PathVariable Long fileId, @PathVariable Long targetUserId) {
        this.fileService.revokeShare(fileId, targetUserId);
    }

    @GetMapping("/shared-with-me")
    @Operation(summary = "Velem megosztott fájlok", description = "Visszaadja a bejelentkezett felhasználóval megosztott fájlokat.")
    public List<SharedFileDTO> listSharedWithMe() {
        return this.fileService.listFilesSharedWithMe();
    }
}
