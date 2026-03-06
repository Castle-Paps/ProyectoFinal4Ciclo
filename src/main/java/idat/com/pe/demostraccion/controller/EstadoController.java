package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.EstadoDto;
import idat.com.pe.demostraccion.service.EstadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/paseadmin/estado")
public class EstadoController {

    private final EstadoService estadoService;

    public EstadoController(EstadoService estadoService) {
        this.estadoService = estadoService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("estadoList", estadoService.getAllEstados().stream().map(estado -> {
            EstadoDto dto = new EstadoDto();
            dto.setEstadoID(estado.getEstadoID());
            dto.setNombre(estado.getNombre());
            dto.setDescripcion(estado.getDescripcion());
            return dto;
        }).toList());
        return "paseadmin/estado/index";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("estado", new EstadoDto());
        return "paseadmin/estado/create";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        EstadoDto dto = estadoService.getEstadoDtoById(id);
        if (dto != null) {
            model.addAttribute("estado", dto);
            return "paseadmin/estado/edit";
        }
        return "redirect:/paseadmin/estado";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("estado") EstadoDto dto) {
        estadoService.createEstado(dto);
        return "redirect:/paseadmin/estado";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("estado") EstadoDto dto) {
        estadoService.editEstado(dto);
        return "redirect:/paseadmin/estado";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        estadoService.deleteEstado(id);
        return "redirect:/paseadmin/estado";
    }
}