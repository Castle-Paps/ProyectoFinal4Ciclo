package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.SedeDto;
import idat.com.pe.demostraccion.model.Sede;
import idat.com.pe.demostraccion.repository.EstadoRepository;
import idat.com.pe.demostraccion.service.EstadoService;
import idat.com.pe.demostraccion.service.SedeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/paseadmin/sede")
public class SedeController {

    private final SedeService sedeService;
    private final EstadoRepository estadoRepository;

    public SedeController(SedeService sedeService, EstadoRepository estadoRepository) {
        this.sedeService = sedeService;
        this.estadoRepository = estadoRepository;
    }

    @GetMapping
    public String index(Model model) {
        List<Sede> sedes = sedeService.getAllSedes();
        model.addAttribute("sedeList", sedes);
        return "paseadmin/sede/index";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("sede", new SedeDto());
        model.addAttribute("estadoList", estadoRepository.findAll());
        return "paseadmin/sede/create";
    }


    @PostMapping("/register")
    public String register(@ModelAttribute("sede") SedeDto dto) {
        sedeService.createSede(dto);
        return "redirect:/paseadmin/sede";
    }


    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        SedeDto dto = sedeService.getSedeDtoById(id);
        if (dto == null) {
            return "redirect:/paseadmin/sede";
        }
        model.addAttribute("sede", dto);
        model.addAttribute("estadoList", estadoRepository.findAll()); // 🔹 Agregado
        return "paseadmin/sede/edit";
    }


    @PostMapping("/update")
    public String update(@ModelAttribute("sede") SedeDto dto) {
        sedeService.editSede(dto);
        return "redirect:/paseadmin/sede";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        sedeService.deleteSede(id);
        return "redirect:/paseadmin/sede";
    }
}

