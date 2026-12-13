package com.l1fu21.fileshare.repository;

import java.time.LocalDateTime;

public interface FileSummaryProjection {
    Long getId();
    String getTitle();
    String getDescription();
    String getFileName();
    String getExtension();
    Long getFileSize();
    LocalDateTime getCreatedAt();
    Long getOwnerId();
    String getOwnerUsername();
    String getOwnerEmail();
}
