package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.EmpresaDiag;
import gob.cdc.mastersservice.repository.EmpresaDiagRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.EmpresaDiagCreateReq;
import gob.cdc.mastersservice.web.dto.EmpresaDiagDto;
import gob.cdc.mastersservice.web.dto.EmpresaDiagUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service @RequiredArgsConstructor
public class EmpresaDiagService {
    private final EmpresaDiagRepository repo;
    private static final DateTimeFormatter F=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private EmpresaDiagDto toDto(EmpresaDiag e){
        return new EmpresaDiagDto(e.getId(), e.getIdEmpresa(), e.getIdDiag(), e.getCie10(),
                e.getEliminado()==null?true:!e.getEliminado(),
                e.getFechaModificacion()==null?null:e.getFechaModificacion().format(F));
    }

    public ResponseEntity<?> list(Pageable pageable){
        Page<EmpresaDiag> p=repo.findAll(pageable);
        List<EmpresaDiagDto> content=p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content,p.getNumber(),p.getSize(),
                p.getTotalElements(),p.getTotalPages(),p.isFirst(),p.isLast()));
    }

    public ResponseEntity<?> get(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(e->ResponseEntity.ok(toDto(e)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(EmpresaDiagCreateReq req){
        EmpresaDiag e=new EmpresaDiag();
        e.setIdEmpresa(req.idEmpresa());
        e.setIdDiag(req.idDiag());
        e.setCie10(req.cie10());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, EmpresaDiagUpdateReq req){
        return repo.findById(id).<ResponseEntity<?>>map(e->{
            e.setCie10(req.cie10());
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
