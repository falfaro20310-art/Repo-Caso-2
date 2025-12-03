package com.tunombre.plataforma.service;

import com.tunombre.plataforma.domain.Rol;
import java.util.List;

public interface RolService {
    List<Rol> listar();
    Rol guardar(Rol rol);
    Rol buscar(Long id);
    void eliminar(Long id);
}
