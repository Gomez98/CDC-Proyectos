package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.EnfMetodoCondicion;
import gob.cdc.mastersservice.repository.EnfMetodoCondicionRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.EnfMetodoCondCreateReq;
import gob.cdc.mastersservice.web.dto.EnfMetodoCondDto;
import gob.cdc.mastersservice.web.dto.EnfMetodoCondUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service @RequiredArgsConstructor
public class EnfMetodoCondicionService {
    private final EnfMetodoCondicionRepository repo;
    private static final DateTimeFormatter F=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private EnfMetodoCondDto toDto(EnfMetodoCondicion e){
        return new EnfMetodoCondDto(e.getId(), e.getIdEnfermedadMetodo(), e.getIdCondicion(),
                e.getEliminado()==null?true:!e.getEliminado(),
                e.getFechaModificacion()==null?null:e.getFechaModificacion().format(F));
    }

    public ResponseEntity<?> list(Pageable pageable){
        Page<EnfMetodoCondicion> p=repo.findAll(pageable);
        List<EnfMetodoCondDto> content=p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content,p.getNumber(),p.getSize(),
                p.getTotalElements(),p.getTotalPages(),p.isFirst(),p.isLast()));
    }

    public ResponseEntity<?> get(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(e->ResponseEntity.ok(toDto(e)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(EnfMetodoCondCreateReq req){
        EnfMetodoCondicion e=new EnfMetodoCondicion();
        e.setIdEnfermedadMetodo(req.idEnfermedadMetodo());
        e.setIdCondicion(req.idCondicion());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, EnfMetodoCondUpdateReq req){
        return repo.findById(id).<ResponseEntity<?>>map(e->{
            e.setEliminado(!req.activo());
            e.setFechaModificacion(Now.Lima());
            e.setTipoOperacion("U");
            return ResponseEntity.ok(toDto(repo.save(e)));
        }).orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> softDelete(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(e->{
            e.setEliminado(true);
            e.setFechaModificacion(Now.Lima());
            e.setTipoOperacion("D");
            return ResponseEntity.ok(toDto(repo.save(e)));
        }).orElseGet(()->ResponseEntity.notFound().build());
    }
}

