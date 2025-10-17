package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.TipoDocumento;
import gob.cdc.mastersservice.repository.TipoDocumentoRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.PageResponse;
import gob.cdc.mastersservice.web.dto.TipoDocumentoCreateReq;
import gob.cdc.mastersservice.web.dto.TipoDocumentoDto;
import gob.cdc.mastersservice.web.dto.TipoDocumentoUpdateReq;
import gob.cdc.mastersservice.web.mapper.TipoDocumentoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @RequiredArgsConstructor
public class TipoDocumentoService {

    private final TipoDocumentoRepository repo;

    public ResponseEntity<?> list(Pageable pageable) {
        Page<TipoDocumento> p = repo.findAll(pageable);
        List<TipoDocumentoDto> content = p.stream().map(TipoDocumentoMapper::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content, p.getNumber(), p.getSize(),
                p.getTotalElements(), p.getTotalPages(), p.isFirst(), p.isLast()));
    }

    public ResponseEntity<?> get(Integer id) {
        return repo.findById(id)
                .map(TipoDocumentoMapper::toDto)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(TipoDocumentoCreateReq req) {
        TipoDocumento e = new TipoDocumento();
        e.setIdCdc(req.idCdc());
        e.setTipoMinsa(req.tipoMinsa().toUpperCase());
        e.setDescripcion(req.descripcion());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(TipoDocumentoMapper.toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, TipoDocumentoUpdateReq req) {
        return repo.findById(id)
                .map(e -> {
                    e.setTipoMinsa(req.tipoMinsa().toUpperCase());
                    e.setDescripcion(req.descripcion());
                    e.setEliminado(!req.activo());
                    e.setFechaModificacion(Now.Lima());
                    e.setTipoOperacion("U");
                    return ResponseEntity.ok(TipoDocumentoMapper.toDto(repo.save(e)));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> softDelete(Integer id) {
        return repo.findById(id)
                .map(e -> {
                    e.setEliminado(true);
                    e.setFechaModificacion(Now.Lima());
                    e.setTipoOperacion("D");
                    return ResponseEntity.ok(TipoDocumentoMapper.toDto(repo.save(e)));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
