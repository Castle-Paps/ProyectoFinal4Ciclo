package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.DetallesDeReservaDto;
import idat.com.pe.demostraccion.dto.PagoDto;
import idat.com.pe.demostraccion.dto.ReservaDto;
import idat.com.pe.demostraccion.dto.ServicioDto;
import idat.com.pe.demostraccion.model.Pago;
import idat.com.pe.demostraccion.repository.MetodoPagoRepository;
import idat.com.pe.demostraccion.repository.PagoRepository;
import idat.com.pe.demostraccion.service.PagoService;
import idat.com.pe.demostraccion.service.ReservaService;
import idat.com.pe.demostraccion.service.ReservaServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/users")
public class PagoController {
    private final PagoService pagoService;
    private final MetodoPagoRepository metodoPagoRepository;
    private final ReservaService reservaService;
    private final ReservaServicioService reservaServicioService;
    private final PagoRepository pagoRepository;

    public PagoController(PagoService pagoService, MetodoPagoRepository metodoPagoRepository, ReservaService reservaService, ReservaServicioService reservaServicioService, PagoRepository pagoRepository) {
        this.pagoService = pagoService;
        this.metodoPagoRepository = metodoPagoRepository;
        this.reservaService = reservaService;
        this.reservaServicioService = reservaServicioService;
        this.pagoRepository = pagoRepository;
    }

    @GetMapping("/pago/{reservaIdPago}")
    public String mostrarFormularioPago(@PathVariable Integer reservaIdPago, Model model) {
        PagoDto pagoDto = pagoService.prepararPago(reservaIdPago);
        DetallesDeReservaDto detalles = reservaService.obtenerDetallePorId(reservaIdPago);
        List<ServicioDto> servicios = reservaServicioService.listarServiciosPorReservaDto(reservaIdPago);
        pagoDto.setComprobante("PA-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        model.addAttribute("pagoDto", pagoDto);
        model.addAttribute("reserva", detalles);
        model.addAttribute("servicios", servicios);
        model.addAttribute("metodosPago", metodoPagoRepository.findAll());

        return "users/formulario";
    }


    @PostMapping("/registrar")
    public String registrarPago(@ModelAttribute PagoDto pagoDto) {
        pagoService.registrarPago(pagoDto);
        return "redirect:/users/reservados";
    }


}
