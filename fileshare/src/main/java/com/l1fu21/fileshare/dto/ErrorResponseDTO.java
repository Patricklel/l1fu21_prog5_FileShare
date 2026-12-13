package com.l1fu21.fileshare.dto;

import java.time.LocalDateTime;

public class ErrorResponseDTO {
    private final LocalDateTime timestamp;
    private final int status;
    private final String message;

    public ErrorResponseDTO(int status, String message) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return this.timestamp;
    }

    public int getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
    }
}
