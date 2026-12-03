package pe.edu.academico.controller;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pe.edu.academico.model.Estudiante;
import pe.edu.academico.repository.EstudianteRepository;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin
public class EstudianteController {
    private final EstudianteRepository repo;
    public EstudianteController(EstudianteRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Estudiante> listar(@RequestParam(required = false) String q) {
        if (q == null || q.isBlank()) return repo.findAll();
        return repo.findByCodigoContainingIgnoreCaseOrNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(q, q, q);
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(@Valid @RequestBody Estudiante e) {
        e.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id, @Valid @RequestBody Estudiante e) {
        return repo.findById(id).map(x -> {
            x.setCodigo(e.getCodigo()); x.setNombres(e.getNombres());
            x.setApellidos(e.getApellidos()); x.setCorreo(e.getCorreo());
            x.setCarrera(e.getCarrera()); x.setSemestre(e.getSemestre());
            return ResponseEntity.ok(repo.save(x));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = ex.getBindingResult().getFieldErrors().stream()
            .collect(Collectors.toMap(f -> f.getField(), f -> f.getDefaultMessage(), (a, b) -> a));
        return ResponseEntity.badRequest().body(errores);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> duplicado(DataIntegrityViolationException ex) {
        return ResponseEntity.badRequest().body(Map.of("codigo", "El codigo ya existe"));
    }
}
