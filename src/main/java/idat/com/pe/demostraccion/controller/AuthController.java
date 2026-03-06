package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.dto.RegisterUserDto;
import idat.com.pe.demostraccion.dto.UserSecurityDto;
import idat.com.pe.demostraccion.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/pagina")
    public String Entrada(){return "auth/pagina";}


    @GetMapping("/login")
    public String login(){
        return "auth/login";
    }

    @GetMapping("/login-success")
    public String loginSuccess(HttpServletRequest request){
        HttpSession userSession = request.getSession();
        UserDetails userDetails = (UserDetails)
                SecurityContextHolder.getContext()
                        .getAuthentication().getPrincipal();
        UserSecurityDto securityDto = (UserSecurityDto)userDetails;
        userSession.setAttribute("nomusuario",
                securityDto.getUsername());
        return "auth/pagina";
    }


    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @GetMapping("/registro")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("usuario", new RegisterUserDto());
        return "auth/registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(@ModelAttribute("usuario") RegisterUserDto dto) {
        usuarioService.registerUser(dto);
        return "redirect:/auth/login";
    }

}
