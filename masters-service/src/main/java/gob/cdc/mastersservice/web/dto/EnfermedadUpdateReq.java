package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EnfermedadUpdateReq(@NotBlank @Size(max=50) String descripcion, @NotNull Boolean activo) {}
