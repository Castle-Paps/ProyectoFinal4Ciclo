package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.TipoHabitacionDto;
import idat.com.pe.demostraccion.model.TipoHabitacion;
import idat.com.pe.demostraccion.repository.TipoHabitacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoHabitacionService {

    private final TipoHabitacionRepository tipoHabitacionRepository;

    public TipoHabitacionService(TipoHabitacionRepository tipoHabitacionRepository) {
        this.tipoHabitacionRepository = tipoHabitacionRepository;
    }

    public List<TipoHabitacion> getAllTipoHabitaciones() {
        return tipoHabitacionRepository.findAll();
    }

    public TipoHabitacion getTipoHabitacionById(Integer id) {
        return tipoHabitacionRepository.findById(id).orElse(null);
    }

    public TipoHabitacionDto getTipoHabitacionDtoById(Integer id) {
        TipoHabitacion tipo = getTipoHabitacionById(id);
        if (tipo != null) {
            TipoHabitacionDto dto = new TipoHabitacionDto();
            dto.setTipohabitacionid(tipo.getTipoHabitacionID());
            dto.setNombre(tipo.getNombre());
            dto.setPrecio(tipo.getPrecio());
            dto.setCapacidad(tipo.getCapacidad());
            return dto;
        }
        return null;
    }

    public void createTipoHabitacion(TipoHabitacionDto dto) {
        TipoHabitacion tipo = new TipoHabitacion();
        tipo.setNombre(dto.getNombre());
        tipo.setPrecio(dto.getPrecio());
        tipo.setCapacidad(dto.getCapacidad());
        tipoHabitacionRepository.save(tipo);
    }

    public void editTipoHabitacion(TipoHabitacionDto dto) {
        TipoHabitacion tipo = getTipoHabitacionById(dto.getTipohabitacionid());
        if (tipo != null) {
            tipo.setNombre(dto.getNombre());
            tipo.setPrecio(dto.getPrecio());
            tipo.setCapacidad(dto.getCapacidad());
            tipoHabitacionRepository.save(tipo);
        }
    }

    public void deleteTipoHabitacion(Integer id) {
        tipoHabitacionRepository.deleteById(id);
    }

}
