package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.model.Habitacion;
import idat.com.pe.demostraccion.model.Reserva;
import idat.com.pe.demostraccion.model.Usuario;
import idat.com.pe.demostraccion.repository.HabitacionRepository;
import idat.com.pe.demostraccion.repository.ReservaRepository;
import idat.com.pe.demostraccion.repository.UsuarioRepository;
import idat.com.pe.demostraccion.service.HabitacionService;
import idat.com.pe.demostraccion.service.ReservaService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/users")
public class FechaReservaController {
    private final HabitacionService habitacionService;
    private final ReservaService reservaService;
    private final UsuarioRepository usuarioRepository;
    private final ReservaRepository reservaRepository;
    private final HabitacionRepository habitacionRepository;

    public FechaReservaController(HabitacionService habitacionService, ReservaService reservaService, UsuarioRepository usuarioRepository, ReservaRepository reservaRepository, HabitacionRepository habitacionRepository) {
        this.habitacionService = habitacionService;
        this.reservaService = reservaService;
        this.usuarioRepository = usuarioRepository;
        this.reservaRepository = reservaRepository;
        this.habitacionRepository = habitacionRepository;
    }

    @GetMapping("/listados")
    public String index(Model model) {
        model.addAttribute("habitaciones", habitacionService.getAllHabitaciones());
        return "users/listados";
    }

    @GetMapping("/fechareserva/{id}")
    public String index(@PathVariable Integer id, Model model) {
        var habitacion = habitacionService.getHabitacionDtoById(id);

        Reserva reserva = new Reserva();
        Habitacion habitacionRef = new Habitacion();
        habitacionRef.setHabitacionID(id);
        reserva.setHabitacion(habitacionRef);

        model.addAttribute("habitacion", habitacion);
        model.addAttribute("reserva", reserva);
        return "users/fechareserva";
    }

    @PostMapping("/crear")
    public String crear(@ModelAttribute("reserva") Reserva reserva) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Usuario usuario = usuarioRepository.findByNomusuario(username);
        Habitacion habitacion = habitacionRepository.findById(
                reserva.getHabitacion().getHabitacionID()
        ).orElseThrow(() -> new RuntimeException("Habitación no encontrada"));

        reserva.setUsuario(usuario);
        reserva.setFechaRegistro(LocalDateTime.now());
        reserva.setEstado(null);

        reservaRepository.save(reserva);

        return "redirect:/users/listados";
    }

    @GetMapping("/reservados")
    public String listarMisReservas(Model model, Authentication auth) {
        String username = auth.getName();

        Usuario usuario = usuarioRepository.findByNomusuario(username);

        model.addAttribute("reservas", reservaService.getReservasByUsuario(usuario.getUsuarioid()));

        return "users/reservados";
    }


}

