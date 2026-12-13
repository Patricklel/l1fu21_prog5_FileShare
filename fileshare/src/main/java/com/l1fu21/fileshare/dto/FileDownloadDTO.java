package com.l1fu21.fileshare.dto;

public class FileDownloadDTO {
    private final String downloadFilename;
    private final String contentType;
    private final byte[] content;

    public FileDownloadDTO(String downloadFilename, String contentType, byte[] content) {
        this.downloadFilename = downloadFilename;
        this.contentType = contentType;
        this.content = content;
    }

    public String getDownloadFilename() {
        return this.downloadFilename;
    }

    public String getContentType() {
        return this.contentType;
    }

    public byte[] getContent() {
        return this.content;
    }
}
