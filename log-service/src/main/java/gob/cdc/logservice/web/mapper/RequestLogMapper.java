package gob.cdc.logservice.web.mapper;

import gob.cdc.logservice.domain.entity.ApiRequestLog;
import gob.cdc.logservice.web.dto.CreateRequestLogRequest;
import gob.cdc.logservice.web.dto.RequestLogRowDto;

import java.time.LocalDateTime;

public final class RequestLogMapper {
    private RequestLogMapper(){}

    public static ApiRequestLog toEntity(CreateRequestLogRequest r){
        var e = new ApiRequestLog();
        e.setApiUsuarioId(r.apiUsuarioId());
        e.setEndpoint(nvl(r.endpoint()));
        e.setHttpMethod(nvl(r.httpMethod()));
        e.setRequestPayload(tr(r.requestPayload(),2000));
        e.setResponseStatus(tr(r.responseStatus(),100));
        e.setResponsePayload(tr(r.responsePayload(),2000));
        e.setIpAddress(tr(r.ipAddress(),100));
        e.setUserAgent(tr(r.userAgent(),100));
        e.setCreatedAt(LocalDateTime.now());
        return e;
    }

    public static RequestLogRowDto toRow(ApiRequestLog e){
        return new RequestLogRowDto(
                e.getId(),
                e.getCreatedAt(),
                e.getApiUsuarioId()!=null? String.valueOf(e.getApiUsuarioId()) : null,
                e.getHttpMethod(),
                e.getEndpoint(),
                e.getResponseStatus(),
                null, // durationMs (no está en la tabla)
                e.getIpAddress()
        );
    }

    private static String nvl(String s){return s==null? "": s;}
    private static String tr(String s, int n){ if(s==null) return null; return s.length()<=n?s:s.substring(0,n); }
}
