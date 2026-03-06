package idat.com.pe.demostraccion.controller;

import idat.com.pe.demostraccion.model.Pago;
import idat.com.pe.demostraccion.repository.PagoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/paseadmin")
public class ListadosPagadosController {

    private final PagoRepository pagoRepository;

    public ListadosPagadosController(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    @GetMapping("/reservas")
    public String listarReservasAdmin(Model model) {
        List<Pago> pagos = pagoRepository.findAll();
        model.addAttribute("pagos", pagos);
        return "paseadmin/verreservados";
    }
}
