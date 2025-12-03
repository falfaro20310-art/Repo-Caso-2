package com.tunombre.plataforma.repository;

import com.tunombre.plataforma.domain.Usuario;
import com.tunombre.plataforma.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDateTime;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    List<Usuario> findByRol(Rol rol);

    List<Usuario> findByFechaCreacionBetween(LocalDateTime inicio, LocalDateTime fin);

    List<Usuario> findByCorreoContainingOrNombreContaining(String correo, String nombre);

    long countByActivo(boolean activo);

    List<Usuario> findAllByOrderByFechaCreacionAsc();
}
