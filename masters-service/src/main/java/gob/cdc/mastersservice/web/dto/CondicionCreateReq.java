package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CondicionCreateReq(
        @NotBlank @Size(max=200) String descripcion,
        @NotBlank @Size(max=2) String abrevSql,
        @NotNull Boolean aplica, @NotNull Boolean activo) {}