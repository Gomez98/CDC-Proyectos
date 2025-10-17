package gob.cdc.logservice.service;

import gob.cdc.logservice.domain.entity.ApiRequestLog;
import gob.cdc.logservice.repository.ApiRequestLogRepository;
import gob.cdc.logservice.service.spec.RequestLogSpecifications;
import gob.cdc.logservice.web.dto.*;
import gob.cdc.logservice.web.mapper.RequestLogMapper;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.*;

@Service
public class RequestLogService {
    private final ApiRequestLogRepository repo;
    public RequestLogService(ApiRequestLogRepository repo){ this.repo = repo; }

    public ResponseEntity<PageResponse<RequestLogRowDto>> search(
            String clientLike, String method, String endpointLike, String statusLike, String ipLike,
            java.time.LocalDateTime from, java.time.LocalDateTime to,
            int page, int size, String sort) {

        Sort sortBy = (sort==null||sort.isBlank()) ? Sort.by(Sort.Direction.DESC, "createdAt")
                : Sort.by(parseSort(sort));
        Pageable pageable = PageRequest.of(Math.max(page,0), Math.min(Math.max(size,1), 200), sortBy);

        Specification<ApiRequestLog> spec = RequestLogSpecifications.build(
                clientLike, method, endpointLike, statusLike, ipLike, from, to);

        Page<ApiRequestLog> p = repo.findAll(spec, pageable);
        List<RequestLogRowDto> content = p.stream().map(RequestLogMapper::toRow).toList();
        var body = new PageResponse<>(content, p.getNumber(), p.getSize(),
                p.getTotalElements(), p.getTotalPages(), p.isFirst(), p.isLast());
        return ResponseEntity.ok(body);
    }

    public ResponseEntity<RequestLogRowDto> getById(Integer id){
        return repo.findById(id)
                .map(RequestLogMapper::toRow)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<RequestLogRowDto> create(CreateRequestLogRequest req){
        var saved = repo.save(RequestLogMapper.toEntity(req));
        return ResponseEntity.ok(RequestLogMapper.toRow(saved));
    }

    private Sort.Order[] parseSort(String sort) {
        return Arrays.stream(sort.replace(" ", "").split(";"))
                .filter(s -> !s.isEmpty())
                .map(pair -> {
                    String[] p = pair.split(",");
                    String token = p[0].trim();
                    Sort.Direction dir; String field;
                    if (token.startsWith("-")) { dir = Sort.Direction.DESC; field = token.substring(1); }
                    else if (token.startsWith("+")) { dir = Sort.Direction.ASC; field = token.substring(1); }
                    else { field = token; dir = (p.length>1 && "asc".equalsIgnoreCase(p[1].trim())) ? Sort.Direction.ASC : Sort.Direction.DESC; }
                    return new Sort.Order(dir, field);
                }).toArray(Sort.Order[]::new);
    }
}
