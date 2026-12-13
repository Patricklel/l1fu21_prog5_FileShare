package com.l1fu21.fileshare.controller;

import com.l1fu21.fileshare.dto.AdminFileDTO;
import com.l1fu21.fileshare.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Admin oldal", description = "Adminisztrátori kezelőfelület")
public class AdminController {

    private final FileService fileService;

    public AdminController(FileService fileService) {
        this.fileService = fileService;
    }

    @GetMapping("/files")
    @Operation(summary = "Összes fájl keresése", description = "Keresés fájlnévre/címre és/vagy feltöltő felhasználóra.")
    public List<AdminFileDTO> listAllFiles(
            @RequestParam(required = false) String fileName,
            @RequestParam(required = false) String username) {
        return this.fileService.searchAllFilesForAdmin(fileName, username);
    }

    @DeleteMapping("/files/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Fájl törlése (Admin)", description = "Bármely fájl törlése rendszergazdai jogosultsággal.")
    public void deleteFile(@PathVariable Long id) {
        this.fileService.deleteFile(id);
    }
}
