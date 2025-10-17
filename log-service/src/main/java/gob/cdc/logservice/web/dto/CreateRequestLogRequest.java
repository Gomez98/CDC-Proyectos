package gob.cdc.logservice.web.dto;

public record CreateRequestLogRequest(
        Integer apiUsuarioId,
        String endpoint,
        String httpMethod,
        String requestPayload,
        String responseStatus,
        String responsePayload,
        String ipAddress,
        String userAgent
) {}
