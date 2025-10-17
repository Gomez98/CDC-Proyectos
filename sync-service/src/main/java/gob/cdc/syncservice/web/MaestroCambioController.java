package gob.cdc.syncservice.web;

import gob.cdc.syncservice.service.MaestroCambioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/sync/maestros")
public class MaestroCambioController {

    private final MaestroCambioService service;
    public MaestroCambioController(MaestroCambioService service) { this.service = service; }

    /** Historial para el front */
    @GetMapping("/cambios")
    public ResponseEntity<?> history(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sort // ej: "fechaCambio,desc"
    ) {
        return service.history(page, size, sort);
    }

    /** Última versión */
    @GetMapping("/version")
    public ResponseEntity<?> latest() {
        return service.latest();
    }

    /** Comparar versión del móvil */
    @GetMapping("/compare")
    public ResponseEntity<?> compare(@RequestParam(required = false) Integer current) {
        return service.compare(current);
    }

    /** Incrementar versión manualmente (opcional, protegido por rol) */
    @PostMapping("/bump")
    public ResponseEntity<?> bump() {
        return service.bump();
    }
}
