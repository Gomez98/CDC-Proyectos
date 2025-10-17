package gob.cdc.mastersservice.service;

import gob.cdc.mastersservice.domain.entity.ApiUsuario;
import gob.cdc.mastersservice.repository.ApiUsuarioRepository;
import gob.cdc.mastersservice.service.util.Now;
import gob.cdc.mastersservice.web.dto.ApiUsuarioCreateReq;
import gob.cdc.mastersservice.web.dto.ApiUsuarioDto;
import gob.cdc.mastersservice.web.dto.ApiUsuarioUpdateReq;
import gob.cdc.mastersservice.web.dto.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApiUsuarioService {
    private final ApiUsuarioRepository repo;
    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private ApiUsuarioDto toDto(ApiUsuario e) {
        return new ApiUsuarioDto(
                e.getId(), e.getIdEmpresa(), e.getUsuario(), e.getNombre(),
                e.getTokenHoras(), e.getExpiracion(),
                e.getEliminado()==null?true:!e.getEliminado(),
                e.getFechaModificacion()==null?null:e.getFechaModificacion().format(F)
        );
    }

    public ResponseEntity<?> list(Pageable pageable) {
        Page<ApiUsuario> p = repo.findAll(pageable);
        List<ApiUsuarioDto> content = p.stream().map(this::toDto).toList();
        return ResponseEntity.ok(new PageResponse<>(content,p.getNumber(),p.getSize(),
                p.getTotalElements(),p.getTotalPages(),p.isFirst(),p.isLast()));
    }

    public ResponseEntity<?> get(Integer id){
        return repo.findById(id).<ResponseEntity<?>>map(u->ResponseEntity.ok(toDto(u)))
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> create(ApiUsuarioCreateReq req){
        ApiUsuario e = new ApiUsuario();
        e.setIdEmpresa(req.idEmpresa());
        e.setUsuario(req.usuario().toLowerCase());
        e.setNombre(req.nombre());
        e.setContrasenia(req.contrasenia());
        e.setTokenHoras(req.tokenHoras());
        e.setExpiracion(req.expiracion());
        e.setEliminado(!req.activo());
        e.setFechaCreacion(Now.Lima());
        e.setFechaModificacion(Now.Lima());
        e.setTipoOperacion("I");
        return ResponseEntity.ok(toDto(repo.save(e)));
    }

    public ResponseEntity<?> update(Integer id, ApiUsuarioUpdateReq req){
        return repo.findById(id).<ResponseEntity<?>>map(e->{
            e.setNombre(req.nombre());
            e.setTokenHoras(req.tokenHoras());
            e.setExpiracion(req.expiracion());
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

