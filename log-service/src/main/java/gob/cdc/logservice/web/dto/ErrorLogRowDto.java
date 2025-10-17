package gob.cdc.logservice.web.dto;

import java.time.LocalDateTime;

public record ErrorLogRowDto(
        Integer errorId,
        LocalDateTime timestamp,
        String severity,   // derivado del status (500+ Critical, 400+ Error, 300+ Warning)
        String type,       // derivado simple del message (antes de “:”)
        String message,
        String client,     // inIdApiUsuario como string (o mapeo a código)
        String endpoint,
        String ip
) {}
