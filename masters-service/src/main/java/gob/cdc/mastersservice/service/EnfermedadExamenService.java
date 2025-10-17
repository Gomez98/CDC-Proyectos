package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.EnfermedadExamen;
import gob.cdc.mastersservice.repository.EnfermedadExamenRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.EnfExamenCreateReq;
import gob.cdc.mastersservice.web.dto.EnfExamenDto;
import gob.cdc.mastersservice.web.dto.EnfExamenUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service @RequiredArgsConstructor
public class EnfermedadExamenService {
    private final EnfermedadExamenRepository repo;
    private static final DateTimeFormatter F=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private EnfExamenDto toDto(EnfermedadExamen e){
        return new EnfExamenDto(e.getId(), e.getIdEnfermedad(), e.getIdExamen(),
                e.getEliminado()==null?true:!e.getEliminado(),
                e.getFechaModificacion()==null?null:e.getFechaModificacion().format(F));
    }

    public ResponseEntity<?> list(Pageable pageable){
        Page<EnfermedadExamen> p=repo.findAll(pageable);
        List<EnfExamenDto> content=p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content,p.getNumber(),p.getSize(),
                p.getTotalElements(),p.getTotalPages(),p.isFirst(),p.isLast()));
    }

    public ResponseEntity<?> get(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(e->ResponseEntity.ok(toDto(e)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(EnfExamenCreateReq req){
        EnfermedadExamen e=new EnfermedadExamen();
        e.setIdEnfermedad(req.idEnfermedad());
        e.setIdExamen(req.idExamen());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, EnfExamenUpdateReq req){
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

