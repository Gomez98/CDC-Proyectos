package gob.cdc.logservice.service.spec;

import gob.cdc.logservice.domain.entity.ApiErrorLog;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public final class ErrorLogSpecifications {
    private ErrorLogSpecifications(){}

    public static Specification<ApiErrorLog> build(
            String typeLike, String messageLike, String clientLike, String endpointLike, String ipLike,
            LocalDateTime from, LocalDateTime to){
        return Specification.allOf(
                messageLike(messageLike),
                // “type” derivamos del message; si lo quieres filtrar, reutilizamos msgLike:
                typeLike(typeLike),
                joinClientLike(clientLike),
                joinEndpointLike(endpointLike),
                joinIpLike(ipLike),
                createdFrom(from),
                createdTo(to)
        );
    }

    private static Specification<ApiErrorLog> messageLike(String s){
        return (root,q,cb) -> (s==null||s.isBlank())? null :
                cb.like(cb.lower(root.get("message")), "%"+s.toLowerCase()+"%");
    }
    private static Specification<ApiErrorLog> typeLike(String s){
        return (root,q,cb) -> (s==null||s.isBlank())? null :
                cb.like(cb.lower(root.get("message")), "%"+s.toLowerCase()+"%");
    }

    private static Specification<ApiErrorLog> joinClientLike(String s){
        return (root,q,cb) -> {
            if(s==null||s.isBlank()) return null;
            var r = root.join("request", jakarta.persistence.criteria.JoinType.LEFT);
            return cb.like(cb.lower(cb.concat("", r.get("apiUsuarioId"))), "%"+s.toLowerCase()+"%");
        };
    }
    private static Specification<ApiErrorLog> joinEndpointLike(String s){
        return (root,q,cb) -> {
            if(s==null||s.isBlank()) return null;
            var r = root.join("request", jakarta.persistence.criteria.JoinType.LEFT);
            return cb.like(cb.lower(r.get("endpoint")), "%"+s.toLowerCase()+"%");
        };
    }
    private static Specification<ApiErrorLog> joinIpLike(String s){
        return (root,q,cb) -> {
            if(s==null||s.isBlank()) return null;
            var r = root.join("request", jakarta.persistence.criteria.JoinType.LEFT);
            return cb.like(cb.lower(r.get("ipAddress")), "%"+s.toLowerCase()+"%");
        };
    }

    private static Specification<ApiErrorLog> createdFrom(LocalDateTime from){
        return (root,q,cb) -> from==null? null : cb.greaterThanOrEqualTo(root.get("createdAt"), from);
    }
    private static Specification<ApiErrorLog> createdTo(LocalDateTime to){
        return (root,q,cb) -> to==null? null : cb.lessThanOrEqualTo(root.get("createdAt"), to);
    }
}
