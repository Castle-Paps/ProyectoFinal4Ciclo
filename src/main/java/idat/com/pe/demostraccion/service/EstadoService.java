package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.EstadoDto;
import idat.com.pe.demostraccion.model.Estado;
import idat.com.pe.demostraccion.repository.EstadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstadoService {

    private final EstadoRepository estadoRepository;

    public EstadoService(EstadoRepository estadoRepository) {
        this.estadoRepository = estadoRepository;
    }

    public List<Estado> getAllEstados() {
        return estadoRepository.findAll();
    }

    public Estado getEstadoById(Integer id) {
        return estadoRepository.findById(id).orElse(null);
    }

    public EstadoDto getEstadoDtoById(Integer id) {
        Estado estado = getEstadoById(id);
        if (estado != null) {
            EstadoDto dto = new EstadoDto();
            dto.setEstadoID(estado.getEstadoID());
            dto.setNombre(estado.getNombre());
            dto.setDescripcion(estado.getDescripcion());
            return dto;
        }
        return null;
    }

    public void createEstado(EstadoDto dto) {
        Estado estado = new Estado();
        estado.setNombre(dto.getNombre());
        estado.setDescripcion(dto.getDescripcion());
        estadoRepository.save(estado);
    }

    public void editEstado(EstadoDto dto) {
        Estado estado = getEstadoById(dto.getEstadoID());
        if (estado != null) {
            estado.setNombre(dto.getNombre());
            estado.setDescripcion(dto.getDescripcion());
            estadoRepository.save(estado);
        }
    }

    public void deleteEstado(Integer id) {
        estadoRepository.deleteById(id);
    }
}
