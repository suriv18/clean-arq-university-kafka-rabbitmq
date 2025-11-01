package org.softprimesolutions.cleanarquniversity.infrastructure.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Implementación simple de UserDetailsService para demostración
 *
 * En producción, esto debería:
 * - Consultar una base de datos de usuarios
 * - Integrar con un servicio de autenticación externo (OAuth2, LDAP, etc.)
 * - Manejar roles y permisos complejos
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;

    // Simulación de usuarios en memoria (solo para desarrollo/demo)
    private final Map<String, UserDetails> users = new HashMap<>();

    public CustomUserDetailsService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        initializeUsers();
    }

    /**
     * Inicializa usuarios de prueba
     * En producción, eliminar esto y cargar desde BD
     */
    private void initializeUsers() {
        // Admin
        List<GrantedAuthority> adminAuthorities = new ArrayList<>();
        adminAuthorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
        adminAuthorities.add(new SimpleGrantedAuthority("ROLE_USER"));

        users.put("admin", new User(
            "admin",
            passwordEncoder.encode("admin123"),
            adminAuthorities
        ));

        // Estudiante
        List<GrantedAuthority> estudianteAuthorities = new ArrayList<>();
        estudianteAuthorities.add(new SimpleGrantedAuthority("ROLE_ESTUDIANTE"));
        estudianteAuthorities.add(new SimpleGrantedAuthority("ROLE_USER"));

        users.put("estudiante", new User(
            "estudiante",
            passwordEncoder.encode("estudiante123"),
            estudianteAuthorities
        ));

        // Profesor
        List<GrantedAuthority> profesorAuthorities = new ArrayList<>();
        profesorAuthorities.add(new SimpleGrantedAuthority("ROLE_PROFESOR"));
        profesorAuthorities.add(new SimpleGrantedAuthority("ROLE_USER"));

        users.put("profesor", new User(
            "profesor",
            passwordEncoder.encode("profesor123"),
            profesorAuthorities
        ));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails user = users.get(username);

        if (user == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        return user;
    }
}


