package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ApiUsuarioCreateReq(
        @NotNull Integer idEmpresa, @NotBlank @Size(max=100) String usuario,
        @NotBlank @Size(max=100) String nombre, @NotBlank @Size(max=200) String contrasenia,
        @NotNull Integer tokenHoras, @NotNull java.time.LocalDateTime expiracion,
        @NotNull Boolean activo
) {}