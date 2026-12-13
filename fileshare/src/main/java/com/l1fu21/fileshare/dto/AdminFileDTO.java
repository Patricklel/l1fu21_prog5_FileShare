package com.l1fu21.fileshare.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AdminFileDTO {
    private Long id;
    private String title;
    private String description;
    private String fileName;
    private String extension;
    private Long fileSize;
    private LocalDateTime createdAt;
    private Long ownerId;
    private String ownerUsername;
    private String ownerEmail;
    private List<String> sharedWithUsernames = new ArrayList<>();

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

    public Long getOwnerId() {
        return this.ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerUsername() {
        return this.ownerUsername;
    }

    public void setOwnerUsername(String ownerUsername) {
        this.ownerUsername = ownerUsername;
    }

    public String getOwnerEmail() {
        return this.ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public List<String> getSharedWithUsernames() {
        return this.sharedWithUsernames;
    }

    public void setSharedWithUsernames(List<String> sharedWithUsernames) {
        this.sharedWithUsernames = sharedWithUsernames;
    }
}
