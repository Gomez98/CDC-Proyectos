package gob.cdc.mastersservice.web;

import gob.cdc.mastersservice.service.EnfermedadService;
import gob.cdc.mastersservice.web.dto.EnfermedadCreateReq;
import gob.cdc.mastersservice.web.dto.EnfermedadUpdateReq;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/maestros/enfermedades")
@RequiredArgsConstructor
public class EnfermedadController {
    private final EnfermedadService service;

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(defaultValue="0") int page,
                                  @RequestParam(defaultValue="10") int size,
                                  @RequestParam(defaultValue="inIdEnfermedad,asc") String sort){
        String[] sp=sort.split(",");
        Pageable pageable= PageRequest.of(page,size, Sort.by(Sort.Direction.fromString(sp.length>1?sp[1]:"asc"),sp[0]));
        return service.list(pageable);
    }
    @GetMapping("/{id}") public ResponseEntity<?> get(@PathVariable Integer id){ return service.get(id); }
    @PostMapping public ResponseEntity<?> create(@Valid @RequestBody EnfermedadCreateReq req){ return service.create(req); }
    @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Integer id,@Valid @RequestBody EnfermedadUpdateReq req){ return service.update(id,req); }
    @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Integer id){ return service.softDelete(id); }
}
