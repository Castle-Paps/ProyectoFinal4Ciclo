package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.ServicioDto;
import idat.com.pe.demostraccion.model.PK.ReservaServicioId;
import idat.com.pe.demostraccion.model.Reserva;
import idat.com.pe.demostraccion.model.ReservaServicio;
import idat.com.pe.demostraccion.model.Servicio;
import idat.com.pe.demostraccion.repository.ReservaRepository;
import idat.com.pe.demostraccion.repository.ReservaServicioRepository;
import idat.com.pe.demostraccion.repository.ServicioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaServicioService {

    private final ReservaServicioRepository reservaServicioRepository;
    private final ReservaRepository reservaRepository;
    private final ServicioRepository servicioRepository;

    public ReservaServicioService(ReservaServicioRepository reservaServicioRepository,
                                  ReservaRepository reservaRepository,
                                  ServicioRepository servicioRepository) {
        this.reservaServicioRepository = reservaServicioRepository;
        this.reservaRepository = reservaRepository;
        this.servicioRepository = servicioRepository;
    }

    public void guardarServicios(Integer reservaId, List<Integer> serviciosSeleccionados) {
        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        for (Integer servicioId : serviciosSeleccionados) {
            ReservaServicioId id = new ReservaServicioId();
            id.setReservaID(reservaId);
            id.setServicioID(servicioId);

            ReservaServicio rs = new ReservaServicio();
            rs.setId(id);
            rs.setReserva(reserva);

            Servicio servicio = servicioRepository.findById(servicioId)
                    .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
            rs.setServicio(servicio);

            rs.setCantidad(1);

            reservaServicioRepository.save(rs);
        }
    }

    public void eliminarServicio(Integer reservaId, Integer servicioId) {
        ReservaServicioId id = new ReservaServicioId();
        id.setReservaID(reservaId);
        id.setServicioID(servicioId);
        reservaServicioRepository.deleteById(id);
    }


    public List<ReservaServicio> listarPorReserva(Integer reservaId) {
        return reservaServicioRepository.findByReserva_ReservaID(reservaId);
    }

    public List<ServicioDto> listarServiciosPorReservaDto(Integer reservaId) {
        List<ReservaServicio> reservaServicios = listarPorReserva(reservaId);

        return reservaServicios.stream()
                .map(rs -> {
                    Servicio servicio = rs.getServicio();
                    ServicioDto dto = new ServicioDto();
                    dto.setServicioID(servicio.getServicioID());
                    dto.setNombre(servicio.getNombre());
                    dto.setDescripcion(servicio.getDescripcion());
                    dto.setPrecio(servicio.getPrecio());
                    return dto;
                })
                .collect(Collectors.toList());
    }


}
