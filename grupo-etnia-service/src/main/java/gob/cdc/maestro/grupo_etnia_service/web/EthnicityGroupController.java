package gob.cdc.maestro.grupo_etnia_service.web;

import gob.cdc.maestro.grupo_etnia_service.service.EthnicityGroupService;
import gob.cdc.maestro.grupo_etnia_service.web.dto.EthnicGroupRequest;
import gob.cdc.maestro.grupo_etnia_service.web.dto.EthnicityGroupResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ethnic-groups")
@RequiredArgsConstructor
public class EthnicityGroupController {

    private final EthnicityGroupService service;

    @GetMapping
    public Page<EthnicityGroupResponse> list(
            @RequestParam(required = false) String q,
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return service.list(q, pageable);
    }

    @GetMapping("/{id}")
    public EthnicityGroupResponse get(@PathVariable Long id) {
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EthnicityGroupResponse create(@Valid @RequestBody EthnicGroupRequest req) {
        return service.create(req);
    }

    @PutMapping("/{id}")
    public EthnicityGroupResponse update(@PathVariable Long id, @Valid @RequestBody EthnicGroupRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
