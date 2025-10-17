package gob.cdc.logservice.web.dto;

import java.time.LocalDateTime;

public record RequestLogRowDto(
        Integer id,               // requestId que muestras a la derecha
        LocalDateTime timestamp,
        String client,         // mostramos inIdApiUsuario como string (o luego mapeas a código)
        String method,
        String endpoint,
        String status,         // tal como está en DB (si quieres int, cambiamos tipo en entidad)
        Integer durationMs,    // opcional, si más adelante lo persistes
        String ip
) {}
