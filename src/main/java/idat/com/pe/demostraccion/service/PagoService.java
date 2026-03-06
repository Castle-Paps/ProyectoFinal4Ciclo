package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.PagoDto;
import idat.com.pe.demostraccion.model.*;
import idat.com.pe.demostraccion.repository.MetodoPagoRepository;
import idat.com.pe.demostraccion.repository.PagoRepository;
import idat.com.pe.demostraccion.repository.ReservaRepository;
import idat.com.pe.demostraccion.repository.ReservaServicioRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PagoService {
    private final ReservaRepository reservaRepository;
    private final ReservaServicioRepository reservaServicioRepository;
    private final MetodoPagoRepository metodoPagoRepository;
    private final PagoRepository pagoRepository;

    public PagoService(ReservaRepository reservaRepository, ReservaServicioRepository reservaServicioRepository, MetodoPagoRepository metodoPagoRepository, PagoRepository pagoRepository) {
        this.reservaRepository = reservaRepository;
        this.reservaServicioRepository = reservaServicioRepository;
        this.metodoPagoRepository = metodoPagoRepository;
        this.pagoRepository = pagoRepository;
    }

    public PagoDto prepararPago(Integer reservaId) {
        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        long dias = java.time.temporal.ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin());
        if (dias <= 0) dias = 1;
        double costoHabitacion = dias * reserva.getHabitacion().getTipoHabitacion().getPrecio();

        List<ReservaServicio> servicios = reservaServicioRepository.findByReserva_ReservaID(reservaId);
        double costoServicios = servicios.stream()
                .mapToDouble(rs -> rs.getCantidad() * rs.getServicio().getPrecio())
                .sum();
        double total = costoHabitacion + costoServicios;

        PagoDto dto = new PagoDto();
        dto.setReservaIdPago(reservaId);
        dto.setCostoHabitacion(costoHabitacion);
        dto.setCostoServicios(costoServicios);
        dto.setTotal(total);

        return dto;
    }

    public void registrarPago(PagoDto dto) {
        Reserva reserva = reservaRepository.findById(dto.getReservaIdPago())
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        MetodoPago metodo = metodoPagoRepository.findById(dto.getMetodoPagoId())
                .orElseThrow(() -> new RuntimeException("Método de pago no encontrado"));

        Pago pago = new Pago();
        pago.setReserva(reserva);
        pago.setMonto(dto.getTotal());
        pago.setFechaPago(LocalDateTime.now());
        pago.setMetodoPago(metodo);
        pago.setComprobante(dto.getComprobante());


        pagoRepository.save(pago);
    }

    public List<Pago> getAllPagos() {
        return pagoRepository.findAll();
    }

}
