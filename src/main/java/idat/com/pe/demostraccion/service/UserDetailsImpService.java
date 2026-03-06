package idat.com.pe.demostraccion.service;

import idat.com.pe.demostraccion.dto.UserSecurityDto;
import idat.com.pe.demostraccion.model.Rol;
import idat.com.pe.demostraccion.model.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;



import java.util.List;


@Service
public class UserDetailsImpService implements UserDetailsService {
    private final UsuarioService usuarioService;
    public UserDetailsImpService(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        Usuario usuario = usuarioService
                .getUserByNomusuario(username);
        return getUser(usuario, getAuthorities(usuario.getRol()));
    }

    private List<GrantedAuthority> getAuthorities(Rol rol) {
        GrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + rol.getNomrol());
        return List.of(authority);
    }

    private UserSecurityDto getUser(Usuario usuario,
                                    List<GrantedAuthority> authorities){
        UserSecurityDto securityDto = new UserSecurityDto(
                usuario.getNomusuario(),
                usuario.getPassword(),
                usuario.getActivo(),
                true,
                true,
                true,
                authorities);
        securityDto.setCorreo(usuario.getCorreo());
        return securityDto;
    }

}
