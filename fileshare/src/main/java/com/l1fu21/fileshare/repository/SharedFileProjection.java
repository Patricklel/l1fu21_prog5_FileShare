package com.l1fu21.fileshare.repository;

import java.time.LocalDateTime;

public interface SharedFileProjection {
    Long getShareId();
    Long getFileId();
    String getTitle();
    String getDescription();
    String getFileName();
    String getExtension();
    Long getFileSize();
    String getOwnerUsername();
    LocalDateTime getSharedAt();
}
