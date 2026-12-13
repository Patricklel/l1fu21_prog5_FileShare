package com.l1fu21.fileshare.service;

import com.l1fu21.fileshare.dto.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {
    List<FileDTO> listMyFiles();
    FileDTO uploadFile(MultipartFile multipartFile, String title, String description);
    FileDTO updateFileMetadata(Long fileId, SaveFileDTO dto);
    FileDownloadDTO getFileForDownload(Long fileId);
    void deleteMyFile(Long fileId);

    void shareFile(Long fileId, String targetUsername);
    void revokeShare(Long fileId, Long targetUserId);
    List<SharedFileDTO> listFilesSharedWithMe();

    List<AdminFileDTO> searchAllFilesForAdmin(String fileName, String username);
    void deleteFile(Long fileId);
}
