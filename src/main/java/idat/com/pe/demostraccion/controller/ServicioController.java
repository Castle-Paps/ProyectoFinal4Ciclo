package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.ServicioDto;
import idat.com.pe.demostraccion.model.Servicio;
import idat.com.pe.demostraccion.service.EstadoService;
import idat.com.pe.demostraccion.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/paseadmin/service")
public class ServicioController {

        private final ServicioService servicioService;
        private final EstadoService estadoService;

    public ServicioController(ServicioService servicioService, EstadoService estadoService) {
        this.servicioService = servicioService;
        this.estadoService = estadoService;
    }

    @GetMapping("/servicio")
        public String listarServicios(Model model) {
        List<Servicio> servicios = servicioService.getAllServicios();
            model.addAttribute("listaServicios", servicios);
            return "/paseadmin/service/servicio";
        }

        @GetMapping("/nuevo")
        public String nuevoServicio(Model model) {
            model.addAttribute("servicioDto", new ServicioDto());
            model.addAttribute("listaEstados", estadoService.getAllEstados());
            return "/paseadmin/service/nuevo";
        }

        @GetMapping("/editar/{id}")
        public String editarServicio(@PathVariable Integer id, Model model) {
            model.addAttribute("servicioDto", servicioService.getServicioDtoById(id));
            model.addAttribute("listaEstados", estadoService.getAllEstados());
            return "/paseadmin/service/editar";
        }

        @PostMapping("/guardar")
        public String guardarServicio(@ModelAttribute ServicioDto dto) {
            if (dto.getServicioID() == null) {
                servicioService.createServicio(dto);
            } else {
                servicioService.editServicio(dto);
            }
            return "redirect:/paseadmin/service/servicio";
        }

        @GetMapping("/eliminar/{id}")
        public String eliminarServicio(@PathVariable Integer id) {
            servicioService.deleteServicio(id);
            return "redirect:/paseadmin/service/servicio";
        }
    }

