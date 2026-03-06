package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.HabitacionDto;
import idat.com.pe.demostraccion.service.EstadoService;
import idat.com.pe.demostraccion.service.HabitacionService;
import idat.com.pe.demostraccion.service.SedeService;
import idat.com.pe.demostraccion.service.TipoHabitacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/paseadmin/habitacion")
public class HabitacionController {

    private final HabitacionService habitacionService;
    private final EstadoService estadoService;
    private final SedeService sedeService;
    private final TipoHabitacionService tipoHabitacionService;

    public HabitacionController(HabitacionService habitacionService,
                                EstadoService estadoService,
                                SedeService sedeService,
                                TipoHabitacionService tipoHabitacionService) {
        this.habitacionService = habitacionService;
        this.estadoService = estadoService;
        this.sedeService = sedeService;
        this.tipoHabitacionService = tipoHabitacionService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("habitaciones", habitacionService.getAllHabitaciones());
        return "paseadmin/habitacion"; // habitacion.html
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("habitacion", new HabitacionDto());
        model.addAttribute("estados", estadoService.getAllEstados());
        model.addAttribute("sedes", sedeService.getAllSedes());
        model.addAttribute("tiposHabitacion", tipoHabitacionService.getAllTipoHabitaciones());
        return "paseadmin/create"; // create.html
    }

    @PostMapping("/create")
    public String create(@ModelAttribute HabitacionDto habitacionDto) {
        habitacionService.createHabitacion(habitacionDto);
        return "redirect:/paseadmin/habitacion";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        HabitacionDto habitacionDto = habitacionService.getHabitacionDtoById(id);
        if (habitacionDto == null) {
            return "redirect:/paseadmin/habitacion";
        }
        model.addAttribute("habitacion", habitacionDto);
        model.addAttribute("estados", estadoService.getAllEstados());
        model.addAttribute("sedes", sedeService.getAllSedes());
        model.addAttribute("tiposHabitacion", tipoHabitacionService.getAllTipoHabitaciones());
        return "paseadmin/edit"; // edit.html
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute HabitacionDto habitacionDto) {
        habitacionService.editHabitacion(habitacionDto);
        return "redirect:/paseadmin/habitacion";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        habitacionService.deleteHabitacion(id);
        return "redirect:/paseadmin/habitacion";
    }
}
