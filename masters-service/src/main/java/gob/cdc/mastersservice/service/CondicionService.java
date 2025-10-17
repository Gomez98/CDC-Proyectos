package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.Condicion;
import gob.cdc.mastersservice.repository.CondicionRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.CondicionCreateReq;
import gob.cdc.mastersservice.web.dto.CondicionDto;
import gob.cdc.mastersservice.web.dto.CondicionUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service @RequiredArgsConstructor
public class CondicionService {
    private final CondicionRepository repo;
    private static final DateTimeFormatter F=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private CondicionDto toDto(Condicion e){
        return new CondicionDto(e.getId(), e.getDescripcion(), e.getAbrevSql(),
                e.getAplica()!=null && e.getAplica(),
                e.getEliminado()==null?true:!e.getEliminado(),
                e.getFechaModificacion()==null?null:e.getFechaModificacion().format(F));
    }

    public ResponseEntity<?> list(Pageable pageable){
        Page<Condicion> p=repo.findAll(pageable);
        List<CondicionDto> content=p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content,p.getNumber(),p.getSize(),
                p.getTotalElements(),p.getTotalPages(),p.isFirst(),p.isLast()));
    }

    public ResponseEntity<?> get(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(e->ResponseEntity.ok(toDto(e)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(CondicionCreateReq req){
        Condicion e=new Condicion();
        e.setDescripcion(req.descripcion());
        e.setAbrevSql(req.abrevSql().toUpperCase());
        e.setAplica(req.aplica());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, CondicionUpdateReq req){
        return repo.findById(id).<ResponseEntity<?>>map(e->{
            e.setDescripcion(req.descripcion());
            e.setAbrevSql(req.abrevSql().toUpperCase());
            e.setAplica(req.aplica());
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
