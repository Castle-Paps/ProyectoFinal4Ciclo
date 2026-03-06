package idat.com.pe.demostraccion.repository;

import idat.com.pe.demostraccion.model.Reserva;
import idat.com.pe.demostraccion.model.ReservaServicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    List<Reserva> findByUsuario_Usuarioid(Integer usuarioID);
}
