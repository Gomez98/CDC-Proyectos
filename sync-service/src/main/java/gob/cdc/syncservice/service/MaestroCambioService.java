package gob.cdc.syncservice.service;


import gob.cdc.syncservice.domain.entity.MaestroCambio;
import gob.cdc.syncservice.repository.MaestroCambioRepository;
import gob.cdc.syncservice.web.dto.MaestroCambioCompareResponse;
import gob.cdc.syncservice.web.dto.MaestroCambioDto;
import gob.cdc.syncservice.web.dto.PageResponse;
import gob.cdc.syncservice.web.mapper.MaestroCambioMapper;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MaestroCambioService {

    private final MaestroCambioRepository repo;

    public MaestroCambioService(MaestroCambioRepository repo) {
        this.repo = repo;
    }

    /** Devuelve historial paginado */
    public ResponseEntity<PageResponse<MaestroCambioDto>> history(int page, int size, String sort) {
        Sort sortBy = (sort == null || sort.isBlank())
                ? Sort.by(Sort.Direction.DESC, "fechaCambio")
                : Sort.by(parseSort(sort));
        Pageable pageable = PageRequest.of(Math.max(page,0), Math.min(Math.max(size,1), 200), sortBy);

        Page<MaestroCambio> p = repo.findAll(pageable);
        List<MaestroCambioDto> content = p.stream().map(MaestroCambioMapper::toDto).toList();
        return ResponseEntity.ok(
                new PageResponse<>(content, p.getNumber(), p.getSize(),
                        p.getTotalElements(), p.getTotalPages(), p.isFirst(), p.isLast())
        );
    }

    /** Última versión */
    public ResponseEntity<MaestroCambioDto> latest() {
        return repo.findTopByOrderByVersionDesc()
                .map(MaestroCambioMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.ok(new MaestroCambioDto(null, null, 0)));
    }

    /** Comparar versión de cliente (móvil) */
    public ResponseEntity<MaestroCambioCompareResponse> compare(Integer clientVersion) {
        int latest = repo.findTopByOrderByVersionDesc().map(MaestroCambio::getVersion).orElse(0);
        boolean needs = clientVersion == null || !clientVersion.equals(latest);
        return ResponseEntity.ok(new MaestroCambioCompareResponse(clientVersion, latest, needs));
    }

    /** Incrementa versión (llamar desde operaciones de maestros) */
    public ResponseEntity<MaestroCambioDto> bump() {
        int latest = repo.findTopByOrderByVersionDesc().map(MaestroCambio::getVersion).orElse(0);
        MaestroCambio e = new MaestroCambio();
        e.setVersion(latest + 1);
        e.setFechaCambio(LocalDateTime.now());
        MaestroCambio saved = repo.save(e);
        return ResponseEntity.ok(MaestroCambioMapper.toDto(saved));
    }

    private Sort.Order[] parseSort(String sort) {
        return java.util.Arrays.stream(sort.replace(" ", "").split(";"))
                .filter(s -> !s.isEmpty())
                .map(pair -> {
                    String[] p = pair.split(",");
                    String token = p[0].trim();
                    Sort.Direction dir;
                    String field;
                    if (token.startsWith("-")) { dir = Sort.Direction.DESC; field = token.substring(1); }
                    else if (token.startsWith("+")) { dir = Sort.Direction.ASC; field = token.substring(1); }
                    else { field = token; dir = (p.length > 1 && "asc".equalsIgnoreCase(p[1].trim())) ? Sort.Direction.ASC : Sort.Direction.DESC; }
                    return new Sort.Order(dir, field);
                })
                .toArray(Sort.Order[]::new);
    }
}
