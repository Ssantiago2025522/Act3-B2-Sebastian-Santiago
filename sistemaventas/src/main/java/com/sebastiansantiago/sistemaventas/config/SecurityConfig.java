package com.sebastiansantiago.sistemaventas.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/login", "/registro", "/css/**").permitAll()
                        .requestMatchers("/api/usuarios/get").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/api/usuarios/**").hasRole("ADMIN")
                        .requestMatchers("/api/productos/get", "/api/productos/buscar").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/api/productos/**").hasRole("ADMIN")
                        .requestMatchers("/api/clientes/get", "/api/clientes/buscar", "/api/clientes/nuevo", "/api/clientes/guardar").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/api/clientes/**").hasRole("ADMIN")
                        .requestMatchers("/api/ventas/get", "/api/ventas/nuevo", "/api/ventas/guardar").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/api/ventas/**").hasRole("ADMIN")
                        .requestMatchers("/api/detallesVenta/get", "/api/detallesVenta/nuevo", "/api/detallesVenta/guardar").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/api/detallesVenta/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(login -> login
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/home", true)
                        .failureUrl("/login?error")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }
}