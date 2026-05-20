package co.sena.cimm.adso.vacunacion_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional; 
import java.util.List; 
import co.sena.cimm.adso.vacunacion_spring.model.Paciente;

/**
 * Solo la interfaz — Spring genera la implementación completa automáticamente.
 * JpaRepository<Paciente, Long> ya incluye sin escribir código:
 * save(p) → INSERT o UPDATE según si el id es null o no
 * findById(id) → SELECT * FROM pacientes WHERE id = ?
 * findAll() → SELECT * FROM pacientes
 * deleteById(id) → DELETE FROM pacientes WHERE id = ?
 * count() → SELECT COUNT(*) FROM pacientes
 * existsById(id) → SELECT EXISTS(SELECT 1 FROM pacientes WHERE id = ?)
 */

@Repository
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    // Spring genera el SQL a partir del nombre del método:
    // findByDocumento → SELECT * FROM pacientes WHERE documento = ?
    Optional<Paciente> findByDocumento(String documento);

    // findByNombresContainingIgnoreCase →
    // SELECT * FROM pacientes WHERE UPPER(nombres) LIKE UPPER('%texto%')
    List<Paciente> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(String nombres, String apellidos);

    // Método con @Query para SQL personalizado (cuando el nombre sería muy largo)
    @org.springframework.data.jpa.repository.Query("SELECT p FROM Paciente p WHERE p.documento = :doc")
    Optional<Paciente> buscarPorDocumento(@org.springframework.data.repository.query.Param("doc") String doc);

}
