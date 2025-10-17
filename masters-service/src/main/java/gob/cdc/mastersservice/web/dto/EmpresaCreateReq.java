package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmpresaCreateReq(
        @NotBlank @Size(max=11) String ruc,
        @NotBlank @Size(max=200) String razonSocial,
        @NotNull Boolean activo
) {}