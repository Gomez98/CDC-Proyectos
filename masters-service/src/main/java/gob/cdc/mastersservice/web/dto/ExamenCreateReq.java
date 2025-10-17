package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ExamenCreateReq(
        @NotBlank @Size(max=50) String codigo,
        @NotBlank @Size(max=200) String descripcion,
        @NotNull Integer idTipoMetodo,
        @NotNull Boolean activo) {}