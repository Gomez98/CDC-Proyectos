package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.Empresa;
import gob.cdc.mastersservice.repository.EmpresaRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.EmpresaCreateReq;
import gob.cdc.mastersservice.web.dto.EmpresaDto;
import gob.cdc.mastersservice.web.dto.EmpresaUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaService {
    private final EmpresaRepository repo;
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private EmpresaDto toDto(Empresa e) {
        return new EmpresaDto(
                e.getId(), e.getRuc(), e.getRazonSocial(),
                e.getEliminado() == null ? true : !e.getEliminado(),
                e.getFechaModificacion() == null ? null : e.getFechaModificacion().format(F)
        );
    }

    public ResponseEntity<?> list(Pageable pageable) {
        Page<Empresa> p = repo.findAll(pageable);
        List<EmpresaDto> content = p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content, p.getNumber(), p.getSize(),
                p.getTotalElements(), p.getTotalPages(), p.isFirst(), p.isLast()));
    }

    public ResponseEntity<?> get(Integer id) {
        return repo.findById(id).<ResponseEntity<?>>map(e -> ResponseEntity.ok(toDto(e)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(EmpresaCreateReq req) {
        Empresa e = new Empresa();
        e.setRuc(req.ruc());
        e.setRazonSocial(req.razonSocial());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, EmpresaUpdateReq req) {
        return repo.findById(id).<ResponseEntity<?>>map(e -> {
            e.setRazonSocial(req.razonSocial());
            e.setEliminado(!req.activo());
            e.setFechaModificacion(Now.Lima());
            e.setTipoOperacion("U");
            return ResponseEntity.ok(toDto(repo.save(e)));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> softDelete(Integer id) {
        return repo.findById(id).<ResponseEntity<?>>map(e -> {
            e.setEliminado(true);
            e.setFechaModificacion(Now.Lima());
            e.setTipoOperacion("D");
            return ResponseEntity.ok(toDto(repo.save(e)));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
