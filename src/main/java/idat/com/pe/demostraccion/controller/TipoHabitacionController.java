package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.TipoHabitacionDto;
import idat.com.pe.demostraccion.service.TipoHabitacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/paseadmin/room")
public class TipoHabitacionController {

    private final TipoHabitacionService tipoHabitacionService;

    public TipoHabitacionController(TipoHabitacionService tipoHabitacionService) {
        this.tipoHabitacionService = tipoHabitacionService;
    }


    @GetMapping
    public String index(Model model) {
        model.addAttribute("tipoList", tipoHabitacionService.getAllTipoHabitaciones());
        return "paseadmin/room/index";
    }


    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("tipo", new TipoHabitacionDto());
        return "paseadmin/room/create";
    }


    @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable Integer id) {
        model.addAttribute("tipo", tipoHabitacionService.getTipoHabitacionDtoById(id));
        return "paseadmin/room/edit";
    }


    @PostMapping("/register")
    public String register(@ModelAttribute("tipo") TipoHabitacionDto dto) {
        tipoHabitacionService.createTipoHabitacion(dto);
        return "redirect:/paseadmin/room";
    }


    @PostMapping("/update")
    public String update(@ModelAttribute("tipo") TipoHabitacionDto dto) {
        tipoHabitacionService.editTipoHabitacion(dto);
        return "redirect:/paseadmin/room";
    }
}



