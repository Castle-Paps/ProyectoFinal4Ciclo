package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.SedeDto;
import idat.com.pe.demostraccion.model.Estado;
import idat.com.pe.demostraccion.model.Sede;
import idat.com.pe.demostraccion.repository.EstadoRepository;
import idat.com.pe.demostraccion.repository.SedeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SedeService {

    private final SedeRepository sedeRepository;
    private final EstadoRepository estadoRepository; // para buscar Estado por ID

    public SedeService(SedeRepository sedeRepository, EstadoRepository estadoRepository) {
        this.sedeRepository = sedeRepository;
        this.estadoRepository = estadoRepository;
    }

    public List<Sede> getAllSedes() {
        return sedeRepository.findAll();
    }

    public Sede getSedeById(Integer id) {
        return sedeRepository.findById(id).orElse(null);
    }

    public SedeDto getSedeDtoById(Integer id) {
        Sede sede = getSedeById(id);
        if (sede != null) {
            SedeDto dto = new SedeDto();
            dto.setSedeID(sede.getSedeID());
            dto.setNombre(sede.getNombre());
            dto.setDireccion(sede.getDireccion());
            dto.setProvincia(sede.getProvincia());
            dto.setFechaRegistro(sede.getFechaRegistro());
            dto.setEstado(sede.getEstado().getEstadoID());
            return dto;
        }
        return null;
    }

    public void createSede(SedeDto dto) {
        Sede sede = new Sede();
        sede.setNombre(dto.getNombre());
        sede.setDireccion(dto.getDireccion());
        sede.setProvincia(dto.getProvincia());
        sede.setFechaRegistro(LocalDateTime.now());
        Estado estado = new Estado();
        estado.setEstadoID(dto.getEstado());
        sede.setEstado(estado);
        sedeRepository.save(sede);
    }

    public void editSede(SedeDto dto) {
        Sede sede = getSedeById(dto.getSedeID());
        if (sede != null) {
            sede.setNombre(dto.getNombre());
            sede.setDireccion(dto.getDireccion());
            sede.setProvincia(dto.getProvincia());
            sede.setFechaRegistro(dto.getFechaRegistro());
            Estado estado = new Estado();
            estado.setEstadoID(dto.getEstado());
            sede.setEstado(estado);
            sedeRepository.save(sede);
        }
    }

    public void deleteSede(Integer id) {
        sedeRepository.deleteById(id);
    }
}

