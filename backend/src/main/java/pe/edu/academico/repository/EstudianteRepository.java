package pe.edu.academico.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.academico.model.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByCodigoContainingIgnoreCaseOrNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(
            String codigo, String nombres, String apellidos);
}
