package idat.com.pe.demostraccion.repository;

import idat.com.pe.demostraccion.model.PK.ReservaServicioId;
import idat.com.pe.demostraccion.model.ReservaServicio;
import idat.com.pe.demostraccion.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {

}
