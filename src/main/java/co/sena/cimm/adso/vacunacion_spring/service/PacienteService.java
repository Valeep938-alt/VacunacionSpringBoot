package co.sena.cimm.adso.vacunacion_spring.service;

import co.sena.cimm.adso.vacunacion_spring.model.Paciente;
import co.sena.cimm.adso.vacunacion_spring.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * * @Service indica a Spring que esta clase contiene lógica de negocio.
 * Spring la registra como un bean y la inyecta donde se necesite.
 */
@Service
@Transactional // cada método corre dentro de una transacción de BD

public class PacienteService {

    // Inyección de dependencias por constructor — la forma recomendada
    // Spring inyecta automáticamente la implementación de PacienteRepository
    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    /** Lista todos los pacientes ordenados por apellido */
    @Transactional(readOnly = true)
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll().stream().sorted((a, b) -> a.getApellidos().compareTo(b.getApellidos()))
                .toList();
    }

    /** Busca un paciente por ID. Lanza excepción si no existe */
    @Transactional(readOnly = true)
    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente con ID " + id + " no encontrado"));
    }

    /** Busca por número de documento */
    @Transactional(readOnly = true)
    public Optional<Paciente> buscarPorDocumento(String documento) {
        return pacienteRepository.findByDocumento(documento);
    }

    /** Guarda o actualiza un paciente */
    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    /** Elimina un paciente por ID */
    public void eliminar(Long id) {
        if (!pacienteRepository.existsById(id))
            throw new RuntimeException("Paciente no encontrado");
        pacienteRepository.deleteById(id);
    }

}
