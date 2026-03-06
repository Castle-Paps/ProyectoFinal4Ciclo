package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.RegisterUserDto;
import idat.com.pe.demostraccion.model.Rol;
import idat.com.pe.demostraccion.model.Usuario;
import idat.com.pe.demostraccion.repository.RolRepository;
import idat.com.pe.demostraccion.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;


@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, RolRepository rolRepository, BCryptPasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> getAllUsers(){
        return usuarioRepository.findAll();
    }
    public Usuario getUserById(Integer idusuario){
        return usuarioRepository.findById(idusuario).orElse(null);
    }
    public Usuario getUserByNomusuario(String nomusuario){
        return usuarioRepository.findByNomusuario(nomusuario);
    }
    public RegisterUserDto getRegisterUserDto(int idUsuario){
        Usuario usuario = usuarioRepository.findById(idUsuario).orElse(null);
        if(usuario != null){
            RegisterUserDto registerUserDto = new RegisterUserDto();
            registerUserDto.setUsuarioid(usuario.getUsuarioid());
            registerUserDto.setNomusuario(usuario.getNomusuario());
            registerUserDto.setNombre(usuario.getNombre());
            registerUserDto.setApellido(usuario.getApellido());
            registerUserDto.setDni(usuario.getDni());
            registerUserDto.setTelefono(usuario.getTelefono());
            registerUserDto.setCorreo(usuario.getCorreo());
            Rol rolesIds = usuario.getRol();
            Integer rolId = rolesIds.getRolID();
            registerUserDto.setRolId(rolId);
            return registerUserDto;
        }
        return null;
    }
    public void registerUser(RegisterUserDto registerUserDto) {
        Usuario usuario = new Usuario();

        String Password = registerUserDto.getPassword();

        if ("IDAT".equals(registerUserDto.getPassword())){
            Rol rol = rolRepository.findById(1)
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
            usuario.setRol(rol);
        }else {
            Rol rol = rolRepository.findById(2)
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
            usuario.setRol(rol);
        }


        String encryptedPassword = passwordEncoder.encode(Password);
        usuario.setPassword(encryptedPassword);


        usuario.setNomusuario(registerUserDto.getNomusuario());
        usuario.setNombre(registerUserDto.getNombre());
        usuario.setApellido(registerUserDto.getApellido());
        usuario.setCorreo(registerUserDto.getCorreo());
        usuario.setDni(registerUserDto.getDni());
        usuario.setTelefono(registerUserDto.getTelefono());

        usuario.setActivo(true);
        usuario.setFecharegistro(LocalDateTime.now());

        usuarioRepository.save(usuario);
    }
}
