package com.tunombre.plataforma.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.tunombre.plataforma.service.RolService;
import com.tunombre.plataforma.repository.RolRepository;
import com.tunombre.plataforma.domain.Rol;
import java.util.List;

@Service
public class RolServiceImpl implements RolService {

    @Autowired
    private RolRepository repo;

    /**
     *
     * @return
     */
    @Override
    public List<Rol> listar() {
        return repo.findAll();
    }

    @Override
    public Rol guardar(Rol rol) {
        return repo.save(rol);
    }

    @Override
    public Rol buscar(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
