package com.l1fu21.fileshare.dto;

import jakarta.validation.constraints.NotBlank;

public class ShareRequestDTO {

    @NotBlank(message = "A címzett felhasználóneve kötelező.")
    private String username;

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
