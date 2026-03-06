package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.DetallesDeReservaDto;
import idat.com.pe.demostraccion.dto.ReservaDto;
import idat.com.pe.demostraccion.model.Habitacion;
import idat.com.pe.demostraccion.model.Reserva;
import idat.com.pe.demostraccion.model.Usuario;
import idat.com.pe.demostraccion.repository.HabitacionRepository;
import idat.com.pe.demostraccion.repository.ReservaRepository;
import idat.com.pe.demostraccion.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservaService {
    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;
    private final HabitacionRepository habitacionRepository;

    public ReservaService(ReservaRepository reservaRepository, UsuarioRepository usuarioRepository, HabitacionRepository habitacionRepository) {
        this.reservaRepository = reservaRepository;
        this.usuarioRepository = usuarioRepository;
        this.habitacionRepository = habitacionRepository;
    }

    public void createReserva(ReservaDto dto) {
        Reserva reserva = new Reserva();


        Usuario usuario = usuarioRepository.findById(dto.getUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Habitacion habitacion = habitacionRepository.findById(dto.getHabitacion())
                .orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        reserva.setUsuario(usuario);
        reserva.setHabitacion(habitacion);

        reserva.setFechaInicio(dto.getFechaInicio());
        reserva.setFechaFin(dto.getFechaFin());

        reserva.setEstado(null);

        reserva.setFechaRegistro(LocalDateTime.now());

        reservaRepository.save(reserva);

    }

    public List<Reserva> getReservasByUsuario(Integer usuarioid) {
        return reservaRepository.findByUsuario_Usuarioid(usuarioid);
    }

    public DetallesDeReservaDto obtenerDetallePorId(Integer reservaId) {
        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        DetallesDeReservaDto dto = new DetallesDeReservaDto();
        dto.setDireccion(reserva.getHabitacion().getSede().getDireccion());
        dto.setNombreHabitacion(reserva.getHabitacion().getTipoHabitacion().getNombre());
        dto.setSede(reserva.getHabitacion().getSede().getNombre());
        dto.setNumeroHabitacion(reserva.getHabitacion().getNumeroHabitacion());
        dto.setFechaInicio(reserva.getFechaInicio());
        dto.setFechaFin(reserva.getFechaFin());
        dto.setFechaRegistro(reserva.getFechaRegistro());

        return dto;
    }

}
