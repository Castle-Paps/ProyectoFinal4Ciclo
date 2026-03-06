package idat.com.pe.demostraccion.controller;


import idat.com.pe.demostraccion.dto.ReservaServicioDto;
import idat.com.pe.demostraccion.model.Servicio;
import idat.com.pe.demostraccion.repository.ServicioRepository;
import idat.com.pe.demostraccion.service.ReservaServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class ReservaServicioController {
    private final ServicioRepository servicioRepo;
    private final ReservaServicioService reservaServicioService;

    public ReservaServicioController(ServicioRepository servicioRepo,
                                     ReservaServicioService reservaServicioService) {
        this.servicioRepo = servicioRepo;
        this.reservaServicioService = reservaServicioService;
    }

    @GetMapping("/{reservaId}")
    public String mostrarFormulario(@PathVariable Integer reservaId, Model model) {
        List<Servicio> servicios = servicioRepo.findAll();

        ReservaServicioDto dto = new ReservaServicioDto();
        dto.setReservaId(reservaId);

        model.addAttribute("servicios", servicios);
        model.addAttribute("dto", dto);

        return "users/servicios";
    }

    @GetMapping("/ServiciosElegidos/{reservaId}")
    public String listarServiciosElegidos(@PathVariable Integer reservaId, Model model) {
        model.addAttribute("reservaId", reservaId);
        model.addAttribute("serviciosElegidos", reservaServicioService.listarPorReserva(reservaId));
        return "users/servicioselegidos";
    }

    @GetMapping("/eliminarServicios/{reservaId}/{servicioId}")
    public String eliminarServicio(@PathVariable Integer reservaId,
                                   @PathVariable Integer servicioId) {
        reservaServicioService.eliminarServicio(reservaId, servicioId);
        return "redirect:/users/ServiciosElegidos/" + reservaId;
    }

    @PostMapping("/guardar")
    public String guardarServicios(@ModelAttribute ReservaServicioDto dto) {
        reservaServicioService.guardarServicios(dto.getReservaId(), dto.getServiciosSeleccionados());
        return "redirect:/users/reservados"; // Ajusta esta ruta a tu vista de reservas
    }
}
