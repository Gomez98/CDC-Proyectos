package gob.cdc.logservice.web.dto;

public record CreateErrorLogRequest(
        Integer requestId,
        String responseStatus,
        String message,
        String data
) {}
