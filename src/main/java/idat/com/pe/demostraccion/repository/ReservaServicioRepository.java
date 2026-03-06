package idat.com.pe.demostraccion.repository;

import idat.com.pe.demostraccion.model.PK.ReservaServicioId;
import idat.com.pe.demostraccion.model.ReservaServicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservaServicioRepository extends JpaRepository<ReservaServicio, ReservaServicioId> {
    List<ReservaServicio> findByReserva_ReservaID(Integer reservaId);

}
