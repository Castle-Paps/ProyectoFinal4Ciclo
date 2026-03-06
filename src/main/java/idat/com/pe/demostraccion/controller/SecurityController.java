package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.RegisterUserDto;
import idat.com.pe.demostraccion.service.RolService;
import idat.com.pe.demostraccion.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/security")
public class SecurityController {

    private final UsuarioService usuarioService;
    private final RolService rolService;

    public SecurityController(UsuarioService usuarioService, RolService rolService) {
        this.usuarioService = usuarioService;
        this.rolService = rolService;
    }

    @GetMapping("/user")
    public String index(Model model) {
        model.addAttribute("userList", usuarioService.getAllUsers());
        return "security/index";
    }

    @GetMapping("/user/create")
    public String create(Model model) {
        model.addAttribute("user", new RegisterUserDto());
        model.addAttribute("rolList", rolService.getAllRols());
        return "security/user-create";
    }

    @GetMapping("/user/edit/{id}")
    public String edit(Model model,
                         @PathVariable int id) {
        model.addAttribute("user", usuarioService.getRegisterUserDto(id));
        model.addAttribute("rolList", rolService.getAllRols());
        return "security/user-edit";
    }

    @PostMapping("/user/register")
    public String register(@ModelAttribute("user") RegisterUserDto dto) {
        usuarioService.registerUser(dto);
        return "redirect:/security/user";
    }
}
