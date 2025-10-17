package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.Enfermedad;
import gob.cdc.mastersservice.repository.EnfermedadRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.EnfermedadCreateReq;
import gob.cdc.mastersservice.web.dto.EnfermedadDto;
import gob.cdc.mastersservice.web.dto.EnfermedadUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service @RequiredArgsConstructor
public class EnfermedadService {
    private final EnfermedadRepository repo;
    private static final DateTimeFormatter F=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private EnfermedadDto toDto(Enfermedad e){
        return new EnfermedadDto(e.getId(), e.getDescripcion(),
                e.getEliminado()==null?true:!e.getEliminado(),
                e.getFechaModificacion()==null?null:e.getFechaModificacion().format(F));
    }

    public ResponseEntity<?> list(Pageable pageable){
        Page<Enfermedad> p=repo.findAll(pageable);
        List<EnfermedadDto> content=p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content,p.getNumber(),p.getSize(),
                p.getTotalElements(),p.getTotalPages(),p.isFirst(),p.isLast()));
    }

    public ResponseEntity<?> get(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(e->ResponseEntity.ok(toDto(e)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(EnfermedadCreateReq req){
        Enfermedad e=new Enfermedad();
        e.setDescripcion(req.descripcion());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, EnfermedadUpdateReq req){
        return repo.findById(id).<ResponseEntity<?>>map(e->{
            e.setDescripcion(req.descripcion());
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
