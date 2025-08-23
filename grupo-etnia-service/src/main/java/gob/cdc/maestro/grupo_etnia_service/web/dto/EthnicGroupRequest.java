package gob.cdc.maestro.grupo_etnia_service.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EthnicGroupRequest(
        @NotBlank(message = "La descripción es obligatoria")
        @Size(max = 120, message = "Máximo 120 caracteres")
        String description
) {
}
