package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.EnfermedadMetodo;
import gob.cdc.mastersservice.repository.EnfermedadMetodoRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.EnfermedadMetodoCreateReq;
import gob.cdc.mastersservice.web.dto.EnfermedadMetodoDto;
import gob.cdc.mastersservice.web.dto.EnfermedadMetodoUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service @RequiredArgsConstructor
public class EnfermedadMetodoService {
    private final EnfermedadMetodoRepository repo;
    private static final DateTimeFormatter F=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private EnfermedadMetodoDto toDto(EnfermedadMetodo e){
        return new EnfermedadMetodoDto(e.getId(), e.getIdTipoMetodo(), e.getIdEnfermedad(), e.getClasificacion(),
                e.getEliminado()==null?true:!e.getEliminado(),
                e.getFechaModificacion()==null?null:e.getFechaModificacion().format(F));
    }

    public ResponseEntity<?> list(Pageable pageable){
        Page<EnfermedadMetodo> p=repo.findAll(pageable);
        List<EnfermedadMetodoDto> content=p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content,p.getNumber(),p.getSize(),
                p.getTotalElements(),p.getTotalPages(),p.isFirst(),p.isLast()));
    }

    public ResponseEntity<?> get(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(e->ResponseEntity.ok(toDto(e)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(EnfermedadMetodoCreateReq req){
        EnfermedadMetodo e=new EnfermedadMetodo();
        e.setIdTipoMetodo(req.idTipoMetodo());
        e.setIdEnfermedad(req.idEnfermedad());
        e.setClasificacion(req.clasificacion());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, EnfermedadMetodoUpdateReq req){
        return repo.findById(id).<ResponseEntity<?>>map(e->{
            e.setClasificacion(req.clasificacion());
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
