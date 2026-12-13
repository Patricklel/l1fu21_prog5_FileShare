package com.l1fu21.fileshare.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SaveUserDTO {

    @NotBlank(message = "A felhasználónév megadása kötelező.")
    @Size(min = 3, max = 50, message = "A felhasználónév 3 és 50 karakter között legyen.")
    private String username;

    @NotBlank(message = "Az e-mail cím megadása kötelező.")
    @Email(message = "Érvénytelen e-mail formátum.")
    private String email;

    @NotBlank(message = "A jelszó megadása kötelező.")
    @Size(min = 4, max = 100, message = "A jelszó legalább 4 karakter legyen.")
    private String password;

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
