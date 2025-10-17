package gob.cdc.mastersservice.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EmpresaDiagCreateReq(
        @NotNull Integer idEmpresa, @NotNull Integer idDiag,
        @Size(max=10) String cie10, @NotNull Boolean activo) {}
