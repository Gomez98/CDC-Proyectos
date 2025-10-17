package gob.cdc.logservice.service.spec;

import gob.cdc.logservice.domain.entity.ApiRequestLog;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public final class RequestLogSpecifications {
    private RequestLogSpecifications(){}

    public static Specification<ApiRequestLog> build(
            String clientLike, String method, String endpointLike, String statusLike, String ipLike,
            LocalDateTime from, LocalDateTime to){
        return Specification.allOf(
                clientLike(clientLike), methodEq(method), endpointLike(endpointLike),
                statusLike(statusLike), ipLike(ipLike), createdFrom(from), createdTo(to)
        );
    }

    private static Specification<ApiRequestLog> clientLike(String v){
        return (root,q,cb) -> (v==null||v.isBlank())? null :
                cb.like(cb.lower(cb.concat("", root.get("apiUsuarioId"))), "%"+v.toLowerCase()+"%");
    }
    private static Specification<ApiRequestLog> methodEq(String v){
        return (root,q,cb) -> (v==null||v.isBlank())? null :
                cb.equal(cb.upper(root.get("httpMethod")), v.toUpperCase());
    }
    private static Specification<ApiRequestLog> endpointLike(String v){
        return (root,q,cb) -> (v==null||v.isBlank())? null :
                cb.like(cb.lower(root.get("endpoint")), "%"+v.toLowerCase()+"%");
    }
    private static Specification<ApiRequestLog> statusLike(String v){
        return (root,q,cb) -> (v==null||v.isBlank())? null :
                cb.like(cb.lower(root.get("responseStatus")), "%"+v.toLowerCase()+"%");
    }
    private static Specification<ApiRequestLog> ipLike(String v){
        return (root,q,cb) -> (v==null||v.isBlank())? null :
                cb.like(cb.lower(root.get("ipAddress")), "%"+v.toLowerCase()+"%");
    }
    private static Specification<ApiRequestLog> createdFrom(LocalDateTime from){
        return (root,q,cb) -> from==null? null : cb.greaterThanOrEqualTo(root.get("createdAt"), from);
    }
    private static Specification<ApiRequestLog> createdTo(LocalDateTime to){
        return (root,q,cb) -> to==null? null : cb.lessThanOrEqualTo(root.get("createdAt"), to);
    }
}
