package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ApiUsuarioUpdateReq(
        @NotBlank @Size(max=100) String nombre, @NotNull Integer tokenHoras,
        @NotNull java.time.LocalDateTime expiracion, @NotNull Boolean activo
) {}