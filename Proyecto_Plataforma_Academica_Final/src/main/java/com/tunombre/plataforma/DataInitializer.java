package com.tunombre.plataforma;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import com.tunombre.plataforma.repository.RolRepository;
import com.tunombre.plataforma.repository.UsuarioRepository;
import com.tunombre.plataforma.domain.Rol;
import com.tunombre.plataforma.domain.Usuario;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepo;

    @Autowired
    private UsuarioRepository usuarioRepo;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if(rolRepo.count() == 0) {
            Rol admin = rolRepo.save(new Rol("ADMIN"));
            Rol prof = rolRepo.save(new Rol("PROFESOR"));
            Rol est = rolRepo.save(new Rol("ESTUDIANTE"));

            if(usuarioRepo.count() == 0) {
                Usuario u = new Usuario();
                u.setNombre("Admin");
                u.setCorreo("admin@example.com");
                u.setPassword(passwordEncoder.encode("admin123"));
                u.setRol(admin);
                u.setActivo(true);
                usuarioRepo.save(u);
            }
        }
    }
}
