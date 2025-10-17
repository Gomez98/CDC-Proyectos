package gob.cdc.mastersservice.web.dto;

import java.time.LocalDateTime;

public record ApiUsuarioDto(
        Integer id, Integer idEmpresa, String usuario, String nombre, Integer tokenHoras,
        LocalDateTime expiracion, boolean activo, String updatedAt) {}
