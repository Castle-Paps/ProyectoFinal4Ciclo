package idat.com.pe.demostraccion.security;

import idat.com.pe.demostraccion.service.UserDetailsImpService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final UserDetailsImpService userDetailsImpService;

    public SecurityConfig(@Lazy UserDetailsImpService userDetailsImpService) {
        this.userDetailsImpService = userDetailsImpService;
    }

    @Bean
    public SecurityFilterChain config(HttpSecurity httpSecurity)
            throws Exception{
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(
                        auth ->
                                auth.requestMatchers("/auth/pagina",
                                                "/auth/login",
                                        "/auth/registro",
                                        "/resources/**",
                                        "/static/**",
                                        "/css/**",
                                        "/images/**",
                                        "/js/**")
                                        .permitAll()
                                        .requestMatchers("/PaseAdmin/**").hasRole("Administrador")
                                        .requestMatchers("/users/**").hasRole("Usuario")
                                        .anyRequest()
                                        .authenticated()
                ).formLogin(
                        login ->
                                login.loginPage("/auth/login")
                                        .defaultSuccessUrl("/auth/login-success")
                                        .usernameParameter("nomusuario")
                                        .passwordParameter("password")

                ).logout(
                        logout ->
                                logout.logoutUrl("/logout")
                                        .logoutSuccessUrl("/auth/pagina")
                                        .invalidateHttpSession(true)
                ).authenticationProvider(getAuthenticationProvider());
        return httpSecurity.build();

    }

    @Bean
    public AuthenticationProvider getAuthenticationProvider(){
        DaoAuthenticationProvider daoAuthenticationProvider =
                new DaoAuthenticationProvider();
        daoAuthenticationProvider.setPasswordEncoder(
                new BCryptPasswordEncoder());
        daoAuthenticationProvider.setUserDetailsService(
                userDetailsImpService);
        return daoAuthenticationProvider;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
