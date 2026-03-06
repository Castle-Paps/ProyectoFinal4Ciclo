package idat.com.pe.demostraccion.repository;

import idat.com.pe.demostraccion.model.Reserva;
import idat.com.pe.demostraccion.model.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Usuario findByNomusuario(String nomusuario);

    @Transactional
    @Modifying
    @Query(value = """
        UPDATE usuario 
        SET activo = :activo, nombre = :nombre, apellido = :apellido 
        WHERE usuarioid = :usuarioid
        """, nativeQuery = true)
    void updateUser(
            @Param("activo") boolean activo,
            @Param("nombre") String nombre,
            @Param("apellido") String apellido,
            @Param("usuarioid") Integer usuarioid);





}
