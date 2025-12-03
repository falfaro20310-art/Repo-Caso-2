package com.tunombre.plataforma.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.tunombre.plataforma.service.UsuarioService;
import com.tunombre.plataforma.repository.UsuarioRepository;
import com.tunombre.plataforma.domain.Usuario;
import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public List<Usuario> listar() {
        return repo.findAll();
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
            // si la contraseña ya parece ser un hash (comienza con $2a$ o $2b$), no volver a hashear
            if (!(usuario.getPassword().startsWith("$2a$") || usuario.getPassword().startsWith("$2b$") || usuario.getPassword().startsWith("$2y$"))) {
                usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
            }
        }
        return repo.save(usuario);
    }

    @Override
    public Usuario buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
