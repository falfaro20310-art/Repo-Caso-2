package com.tunombre.plataforma.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.tunombre.plataforma.repository.UsuarioRepository;
import com.tunombre.plataforma.repository.RolRepository;
import com.tunombre.plataforma.domain.Rol;
import java.time.LocalDate;

@Controller
@RequestMapping("/consultas")
public class ConsultasController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private RolRepository rolRepo;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("roles", rolRepo.findAll());
        return "consultas/index";
    }

    @GetMapping("/por-rol")
    public String porRol(@RequestParam Long rolId, Model model) {
        Rol rol = rolRepo.findById(rolId).orElse(null);
        model.addAttribute("usuarios", usuarioRepo.findByRol(rol));
        return "consultas/resultados";
    }

    @GetMapping("/por-fechas")
    public String porFechas(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate inicio,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fin,
            Model model) {

        model.addAttribute("usuarios",
                usuarioRepo.findByFechaCreacionBetween(inicio.atStartOfDay(), fin.atTime(23, 59)));
        return "consultas/resultados";
    }

    @GetMapping("/por-coincidencia")
    public String porCoincidencia(@RequestParam String texto, Model model) {
        model.addAttribute("usuarios",
                usuarioRepo.findByCorreoContainingOrNombreContaining(texto, texto));
        return "consultas/resultados";
    }

    @GetMapping("/conteo")
    public String conteo(Model model) {
        long activos = usuarioRepo.countByActivo(true);
        long inactivos = usuarioRepo.countByActivo(false);

        model.addAttribute("activos", activos);
        model.addAttribute("inactivos", inactivos);

        return "consultas/conteo";
    }

    @GetMapping("/ordenados")
    public String ordenados(Model model) {
        model.addAttribute("usuarios", usuarioRepo.findAllByOrderByFechaCreacionAsc());
        return "consultas/resultados";
    }
}
