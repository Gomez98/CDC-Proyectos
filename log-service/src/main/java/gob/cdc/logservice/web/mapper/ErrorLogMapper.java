package gob.cdc.logservice.web.mapper;


import gob.cdc.logservice.domain.entity.ApiErrorLog;
import gob.cdc.logservice.web.dto.CreateErrorLogRequest;
import gob.cdc.logservice.web.dto.ErrorLogRowDto;

import java.time.LocalDateTime;

public final class ErrorLogMapper {
    private ErrorLogMapper(){}

    public static ApiErrorLog toEntity(CreateErrorLogRequest r){
        var e = new ApiErrorLog();
        e.setRequestId(r.requestId());
        e.setResponseStatus(tr(r.responseStatus(),100));
        e.setMessage(tr(r.message(),200));
        e.setData(tr(r.data(),100));
        e.setCreatedAt(LocalDateTime.now());
        return e;
    }

    public static ErrorLogRowDto toRow(ApiErrorLog e){
        var req = e.getRequest();
        String endpoint = req!=null? req.getEndpoint(): null;
        String ip = req!=null? req.getIpAddress(): null;
        String client = req!=null && req.getApiUsuarioId()!=null? String.valueOf(req.getApiUsuarioId()) : null;

        String severity = deriveSeverity(e.getResponseStatus());
        String type = deriveType(e.getMessage());

        return new ErrorLogRowDto(
                e.getId(),
                e.getCreatedAt(),
                severity,
                type,
                e.getMessage(),
                client,
                endpoint,
                ip
        );
    }

    private static String tr(String s, int n){ if(s==null) return null; return s.length()<=n?s:s.substring(0,n); }

    private static String deriveSeverity(String status){
        if(status==null) return "Error";
        try{
            int code = Integer.parseInt(status.replaceAll("\\D",""));
            if(code>=500) return "Critical";
            if(code>=400) return "Error";
            if(code>=300) return "Warning";
            return "Info";
        }catch(Exception ex){ return "Error"; }
    }

    private static String deriveType(String msg){
        if(msg==null) return null;
        int i = msg.indexOf(':');
        return i>0 ? msg.substring(0,i).trim() : msg.trim();
    }
}
