package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.HabitacionDto;
import idat.com.pe.demostraccion.model.Estado;
import idat.com.pe.demostraccion.model.Habitacion;
import idat.com.pe.demostraccion.model.Sede;
import idat.com.pe.demostraccion.model.TipoHabitacion;
import idat.com.pe.demostraccion.repository.HabitacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    public List<Habitacion> getAllHabitaciones() {
        return habitacionRepository.findAll();
    }

    public Habitacion getHabitacionById(Integer id) {
        return habitacionRepository.findById(id).orElse(null);
    }

    public HabitacionDto getHabitacionDtoById(Integer id) {
        Habitacion habitacion = getHabitacionById(id);
        if (habitacion != null) {
            HabitacionDto dto = new HabitacionDto();
            dto.setHabitacionID(habitacion.getHabitacionID());
            dto.setNumeroHabitacion(habitacion.getNumeroHabitacion());
            dto.setEstado(habitacion.getEstado().getEstadoID());
            dto.setSede(habitacion.getSede().getSedeID());
            dto.setTipoHabitacion(habitacion.getTipoHabitacion().getTipoHabitacionID());
            return dto;
        }
        return null;
    }

    public void createHabitacion(HabitacionDto dto) {
        Habitacion habitacion = new Habitacion();
        habitacion.setNumeroHabitacion(dto.getNumeroHabitacion());

        Estado estado = new Estado();
        estado.setEstadoID(dto.getEstado());
        habitacion.setEstado(estado);

        Sede sede = new Sede();
        sede.setSedeID(dto.getSede());
        habitacion.setSede(sede);

        TipoHabitacion tipo = new TipoHabitacion();
        tipo.setTipoHabitacionID(dto.getTipoHabitacion());
        habitacion.setTipoHabitacion(tipo);

        habitacionRepository.save(habitacion);
    }

    public void editHabitacion(HabitacionDto dto) {
        Habitacion habitacion = getHabitacionById(dto.getHabitacionID());
        if (habitacion != null) {
            habitacion.setNumeroHabitacion(dto.getNumeroHabitacion());

            Estado estado = new Estado();
            estado.setEstadoID(dto.getEstado());
            habitacion.setEstado(estado);

            Sede sede = new Sede();
            sede.setSedeID(dto.getSede());
            habitacion.setSede(sede);

            TipoHabitacion tipo = new TipoHabitacion();
            tipo.setTipoHabitacionID(dto.getTipoHabitacion());
            habitacion.setTipoHabitacion(tipo);

            habitacionRepository.save(habitacion);
        }
    }

    public void deleteHabitacion(Integer id) {
        habitacionRepository.deleteById(id);
    }
}
