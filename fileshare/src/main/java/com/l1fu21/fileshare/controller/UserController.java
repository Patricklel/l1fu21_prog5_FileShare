package com.l1fu21.fileshare.controller;

import com.l1fu21.fileshare.dto.SaveUserDTO;
import com.l1fu21.fileshare.dto.UserDTO;
import com.l1fu21.fileshare.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Felhasználók", description = "Regisztráció és felhasználók lekérdezése")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/auth/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Regisztráció", description = "Új felhasználó létrehozása.")
    public UserDTO register(@Valid @RequestBody SaveUserDTO dto) {
        return this.userService.register(dto);
    }

    @GetMapping("/auth/me")
    @Operation(summary = "Aktuális felhasználó", description = "Visszaadja a bejelentkezett felhasználó adatait.")
    public UserDTO currentUser() {
        return this.userService.getCurrentUser();
    }

    @GetMapping("/users")
    @Operation(summary = "Felhasználók listázása", description = "Visszaadja a többi felhasználót.")
    public List<UserDTO> listOtherUsers() {
        return this.userService.listOtherUsers();
    }
}
