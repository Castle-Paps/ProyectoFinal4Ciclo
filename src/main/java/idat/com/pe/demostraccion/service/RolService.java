package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.model.Rol;
import idat.com.pe.demostraccion.repository.RolRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class RolService {
    private final RolRepository rolRepository;
    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }
    public List<Rol> getAllRols() {
        return rolRepository.findAll();
    }
}
