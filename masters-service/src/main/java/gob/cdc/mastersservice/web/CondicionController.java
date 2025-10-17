package gob.cdc.mastersservice.web;

import gob.cdc.mastersservice.service.CondicionService;
import gob.cdc.mastersservice.web.dto.CondicionCreateReq;
import gob.cdc.mastersservice.web.dto.CondicionUpdateReq;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/maestros/condiciones")
@RequiredArgsConstructor
public class CondicionController {
    private final CondicionService service;

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(defaultValue="0") int page,
                                  @RequestParam(defaultValue="10") int size,
                                  @RequestParam(defaultValue="inIdCondicion,asc") String sort){
        String[] sp=sort.split(",");
        Pageable pageable= PageRequest.of(page,size, Sort.by(Sort.Direction.fromString(sp.length>1?sp[1]:"asc"),sp[0]));
        return service.list(pageable);
    }

    @GetMapping("/{id}") public ResponseEntity<?> get(@PathVariable Integer id){ return service.get(id); }
    @PostMapping public ResponseEntity<?> create(@Valid @RequestBody CondicionCreateReq req){ return service.create(req); }
    @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Integer id,@Valid @RequestBody CondicionUpdateReq req){ return service.update(id,req); }
    @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Integer id){ return service.softDelete(id); }
}
