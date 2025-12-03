package com.tunombre.plataforma.service;

import com.tunombre.plataforma.domain.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> listar();
    Usuario guardar(Usuario usuario);
    Usuario buscar(Long id);
    void eliminar(Long id);
}
