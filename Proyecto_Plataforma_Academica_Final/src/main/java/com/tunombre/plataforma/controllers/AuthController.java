package com.tunombre.plataforma.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AuthController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @RequestMapping("/redireccion")
    public String redireccion(Authentication auth) {
        if (auth == null) return "redirect:/login";
        String rol = auth.getAuthorities().stream().findFirst().get().getAuthority();
        return switch (rol) {
            case "ROLE_ADMIN" -> "redirect:/usuarios";
            case "ROLE_PROFESOR" -> "redirect:/reportes";
            default -> "redirect:/perfil";
        };
    }
}
