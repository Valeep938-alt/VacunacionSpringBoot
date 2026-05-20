package co.sena.cimm.adso.vacunacion_spring.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * Entidad JPA — reemplaza Usuario.java + UsuarioDAO.java del proyecto de Servlets.
 * Implementa UserDetails para integración con Spring Security
 * (reemplaza el AuthFilter.java del proyecto original).
 */
@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nombres;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String apellidos;

    @NotBlank
    @Column(nullable = false, unique = true, length = 20)
    private String documento;

    @NotBlank
    @Email
    @Column(nullable = false, length = 100)
    private String email;

    @NotBlank
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    /** Contraseña hasheada con BCrypt (Spring Security) */
    @NotBlank
    @Column(nullable = false, length = 100)
    private String password;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Rol rol;

    @Column(length = 100)
    private String especialidad;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String institucion;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public enum Rol {
        MEDICO, ENFERMERO
    }

    public Usuario() {}

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    /** Retorna nombres + apellidos — igual que en el proyecto de Servlets */
    public String getNombreCompleto() {
        String n = (nombres != null) ? nombres.trim() : "";
        String a = (apellidos != null) ? apellidos.trim() : "";
        if (n.isEmpty()) return a;
        if (a.isEmpty()) return n;
        return n + " " + a;
    }

    public boolean esMedico() {
        return Rol.MEDICO.equals(rol);
    }

    public boolean esEnfermero() {
        return Rol.ENFERMERO.equals(rol);
    }

    // ── Spring Security UserDetails ──────────────────────────────────────────
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Prefijo ROLE_ requerido por Spring Security
        return List.of(new SimpleGrantedAuthority("ROLE_" + rol.name()));
    }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getUsername() { return username; }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public void setUsername(String username) { this.username = username; }

    public void setPassword(String password) { this.password = password; }

    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getInstitucion() { return institucion; }
    public void setInstitucion(String institucion) { this.institucion = institucion; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}