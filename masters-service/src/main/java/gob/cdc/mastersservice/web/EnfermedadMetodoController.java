package gob.cdc.mastersservice.web;

import gob.cdc.mastersservice.service.EnfermedadMetodoService;
import gob.cdc.mastersservice.web.dto.EnfermedadMetodoCreateReq;
import gob.cdc.mastersservice.web.dto.EnfermedadMetodoUpdateReq;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/maestros/enfermedad-metodo")
@RequiredArgsConstructor
public class EnfermedadMetodoController {
    private final EnfermedadMetodoService service;

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(defaultValue="0") int page,
                                  @RequestParam(defaultValue="10") int size,
                                  @RequestParam(defaultValue="inIdEnfermedadMetodo,asc") String sort){
        String[] sp=sort.split(",");
        Pageable pageable= PageRequest.of(page,size, Sort.by(Sort.Direction.fromString(sp.length>1?sp[1]:"asc"),sp[0]));
        return service.list(pageable);
    }

    @GetMapping("/{id}") public ResponseEntity<?> get(@PathVariable Integer id){ return service.get(id); }
    @PostMapping public ResponseEntity<?> create(@Valid @RequestBody EnfermedadMetodoCreateReq req){ return service.create(req); }
    @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Integer id,@Valid @RequestBody EnfermedadMetodoUpdateReq req){ return service.update(id,req); }
    @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Integer id){ return service.softDelete(id); }
}
