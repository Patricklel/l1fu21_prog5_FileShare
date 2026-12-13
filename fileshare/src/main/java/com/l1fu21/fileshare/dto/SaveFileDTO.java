package com.l1fu21.fileshare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SaveFileDTO {

    @NotBlank(message = "A fájl címének megadása kötelező.")
    @Size(max = 150, message = "A cím legfeljebb 150 karakter hosszú lehet.")
    private String title;

    private String description;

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
}
