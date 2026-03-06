package idat.com.pe.demostraccion.repository;

import idat.com.pe.demostraccion.model.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolRepository extends JpaRepository<Rol, Integer> {
    Rol findByNomrol(String nomrol);

}
