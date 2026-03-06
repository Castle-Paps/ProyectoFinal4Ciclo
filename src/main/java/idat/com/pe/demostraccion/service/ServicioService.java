package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.ServicioDto;
import idat.com.pe.demostraccion.model.Estado;
import idat.com.pe.demostraccion.model.Servicio;
import idat.com.pe.demostraccion.repository.ServicioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;
    private final EstadoService estadoService;

    public ServicioService(ServicioRepository servicioRepository, EstadoService estadoService) {
        this.servicioRepository = servicioRepository;
        this.estadoService = estadoService;
    }

    public List<Servicio> getAllServicios() {
        return servicioRepository.findAll();
    }

    public Servicio getServicioById(Integer id) {
        return servicioRepository.findById(id).orElse(null);
    }

    public ServicioDto getServicioDtoById(Integer id) {
        Servicio servicio = getServicioById(id);
        if (servicio != null) {
            ServicioDto dto = new ServicioDto();
            dto.setServicioID(servicio.getServicioID());
            dto.setNombre(servicio.getNombre());
            dto.setDescripcion(servicio.getDescripcion());
            dto.setPrecio(servicio.getPrecio());
            dto.setEstado(servicio.getEstado().getEstadoID());
            return dto;
        }
        return null;
    }

    public void createServicio(ServicioDto dto) {
        Servicio servicio = new Servicio();
        servicio.setNombre(dto.getNombre());
        servicio.setDescripcion(dto.getDescripcion());
        servicio.setPrecio(dto.getPrecio());

        Estado estado = estadoService.getEstadoById(dto.getEstado());
        servicio.setEstado(estado);

        servicioRepository.save(servicio);
    }

    public void editServicio(ServicioDto dto) {
        Servicio servicio = getServicioById(dto.getServicioID());
        if (servicio != null) {
            servicio.setNombre(dto.getNombre());
            servicio.setDescripcion(dto.getDescripcion());
            servicio.setPrecio(dto.getPrecio());

            Estado estado = estadoService.getEstadoById(dto.getEstado());
            servicio.setEstado(estado);

            servicioRepository.save(servicio);
        }
    }

    public void deleteServicio(Integer id) {
        servicioRepository.deleteById(id);
    }
}
