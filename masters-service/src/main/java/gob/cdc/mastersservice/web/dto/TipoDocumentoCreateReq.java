package gob.cdc.mastersservice.web.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TipoDocumentoCreateReq(
        @NotNull Integer idCdc,
        @NotBlank @Size(max=20) String tipoMinsa,
        @NotBlank @Size(max=200) String descripcion,
        @NotNull Boolean activo
) {}