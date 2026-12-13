package com.l1fu21.fileshare.controller;

import com.l1fu21.fileshare.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final UserService userService;

    public PageController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String indexPage(Model model) {
        model.addAttribute("currentUser", this.userService.getCurrentUserEntity());
        return "index";
    }

    @GetMapping("/upload")
    public String uploadPage(Model model) {
        model.addAttribute("currentUser", this.userService.getCurrentUserEntity());
        return "upload";
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
        model.addAttribute("currentUser", this.userService.getCurrentUserEntity());
        return "admin";
    }

    @GetMapping("/access-denied")
    public String accessDeniedPage(Model model) {
        model.addAttribute("currentUser", this.userService.getCurrentUserEntity());
        return "access-denied";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
}
