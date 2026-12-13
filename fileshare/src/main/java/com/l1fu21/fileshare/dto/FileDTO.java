package com.l1fu21.fileshare.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FileDTO {
    private Long id;
    private String title;
    private String description;
    private String fileName;
    private String extension;
    private Long fileSize;
    private LocalDateTime createdAt;
    private List<SharedUserDTO> sharedWith = new ArrayList<>();

    public static class SharedUserDTO {
        private Long userId;
        private String username;

        public SharedUserDTO() {
        }

        public SharedUserDTO(Long userId, String username) {
            this.userId = userId;
            this.username = username;
        }

        public Long getUserId() {
            return this.userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public String getUsername() {
            return this.username;
        }

        public void setUsername(String username) {
            this.username = username;
        }
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getExtension() {
        return this.extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public Long getFileSize() {
        return this.fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public LocalDateTime getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<SharedUserDTO> getSharedWith() {
        return this.sharedWith;
    }

    public void setSharedWith(List<SharedUserDTO> sharedWith) {
        this.sharedWith = sharedWith;
    }
}
