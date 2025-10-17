package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmpresaDiagUpdateReq(@Size(max=10) String cie10, @NotNull Boolean activo) {}