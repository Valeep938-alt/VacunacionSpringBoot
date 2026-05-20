package co.sena.cimm.adso.vacunacion_spring.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA — reemplaza Vacuna.java + VacunaDAO.java del proyecto de Servlets.
 */
@Entity
@Table(name = "vacunas",
        uniqueConstraints = @UniqueConstraint(columnNames = {"lote", "nombre"}, name = "uk_lote_nombre"))
public class Vacuna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String lote;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String laboratorio;

    @NotNull
    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Vacuna() {}

    public Vacuna(String nombre, String lote, String laboratorio, LocalDate fechaVencimiento) {
        this.nombre = nombre;
        this.lote = lote;
        this.laboratorio = laboratorio;
        this.fechaVencimiento = fechaVencimiento;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    /** true si fecha_vencimiento < hoy — igual que en el proyecto de Servlets */
    public boolean estaVencida() {
        if (fechaVencimiento == null) return false;
        return LocalDate.now().isAfter(fechaVencimiento);
    }

    /** "COVID-19 Pfizer (Lote: PF001, Lab: Pfizer)" */
    public String getInfoCompleta() {
        return nombre + " (Lote: " + lote + ", Lab: " + laboratorio + ")";
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }

    public String getLaboratorio() { return laboratorio; }
    public void setLaboratorio(String laboratorio) { this.laboratorio = laboratorio; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}