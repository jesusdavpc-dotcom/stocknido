package co.edu.sena.adso.inventario.config;

import co.edu.sena.adso.inventario.repositorio.UsuarioRepositorio;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SeguridadConfig {

    @Bean
    SecurityFilterChain filtros(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(reglas -> reglas
                        .requestMatchers("/css/**", "/login", "/error").permitAll()
                        .requestMatchers("/usuarios/**", "/compras/**", "/reportes/**").hasRole("ADMINISTRADOR")
                        .requestMatchers("/productos/nuevo", "/productos/*/editar", "/ventas/*/anular")
                        .hasRole("ADMINISTRADOR")
                        .requestMatchers(HttpMethod.POST, "/productos/**").hasRole("ADMINISTRADOR")
                        .anyRequest().authenticated())
                .formLogin(login -> login
                        .loginPage("/login")
                        .usernameParameter("correo")
                        .passwordParameter("clave")
                        .defaultSuccessUrl("/", true)
                        .permitAll())
                .logout(salida -> salida.logoutSuccessUrl("/login?salio"));
        return http.build();
    }

    @Bean
    UserDetailsService usuarios(UsuarioRepositorio repositorio) {
        return correo -> repositorio.findByCorreo(correo)
                .map(u -> User.withUsername(u.getCorreo())
                        .password(u.getClaveHash())
                        .roles(u.getRol().name())
                        .disabled(!u.isActivo())
                        .build())
                .orElseThrow(() -> new UsernameNotFoundException(correo));
    }

    @Bean
    PasswordEncoder codificador() {
        return new BCryptPasswordEncoder();
    }
}