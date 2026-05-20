package co.sena.cimm.adso.vacunacion_spring.service;

import co.sena.cimm.adso.vacunacion_spring.model.Vacuna;
import co.sena.cimm.adso.vacunacion_spring.repository.VacunaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * @Service indica a Spring que esta clase contiene lógica de negocio.
 * Spring la registra como un bean y la inyecta donde se necesite.
 */
@Service
@Transactional // cada método corre dentro de una transacción de BD

public class VacunaService {

    // Inyección de dependencias por constructor — la forma recomendada
    // Spring inyecta automáticamente la implementación de VacunaRepository
    private final VacunaRepository vacunaRepository;

    public VacunaService(VacunaRepository vacunaRepository) {
        this.vacunaRepository = vacunaRepository;
    }

    /** Lista todas las vacunas ordenadas por nombre */
    @Transactional(readOnly = true)
    public List<Vacuna> listarTodas() {
        return vacunaRepository.findAll().stream()
                .sorted((a, b) -> a.getNombre().compareTo(b.getNombre()))
                .toList();
    }

    /** Busca una vacuna por ID. Lanza excepción si no existe */
    @Transactional(readOnly = true)
    public Vacuna buscarPorId(Long id) {
        return vacunaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vacuna con ID " + id + " no encontrada"));
    }

    /** Busca por lote y nombre */
    @Transactional(readOnly = true)
    public Optional<Vacuna> buscarPorLoteYNombre(String lote, String nombre) {
        return vacunaRepository.findByLoteAndNombre(lote, nombre);
    }

    /** Lista vacunas que NO han vencido (fecha vencimiento posterior a hoy) */
    @Transactional(readOnly = true)
    public List<Vacuna> listarVigentes() {
        return vacunaRepository.findByFechaVencimientoAfter(LocalDate.now());
    }

    /** Lista vacunas por laboratorio */
    @Transactional(readOnly = true)
    public List<Vacuna> listarPorLaboratorio(String laboratorio) {
        return vacunaRepository.findByLaboratorio(laboratorio);
    }

    /** Guarda o actualiza una vacuna */
    public Vacuna guardar(Vacuna vacuna) {
        return vacunaRepository.save(vacuna);
    }

    /** Elimina una vacuna por ID */
    public void eliminar(Long id) {
        if (!vacunaRepository.existsById(id))
            throw new RuntimeException("Vacuna no encontrada");
        vacunaRepository.deleteById(id);
    }

}