package gob.cdc.syncservice.web.dto;

public record MaestroCambioCompareResponse(
        Integer clientVersion,
        Integer latestVersion,
        boolean needsSync
) {}
