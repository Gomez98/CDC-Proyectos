package gob.cdc.logservice.service;

import gob.cdc.logservice.domain.entity.ApiErrorLog;
import gob.cdc.logservice.repository.ApiErrorLogRepository;
import gob.cdc.logservice.service.spec.ErrorLogSpecifications;
import gob.cdc.logservice.web.dto.CreateErrorLogRequest;
import gob.cdc.logservice.web.dto.ErrorLogRowDto;
import gob.cdc.logservice.web.dto.PageResponse;
import gob.cdc.logservice.web.mapper.ErrorLogMapper;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ErrorLogService {
    private final ApiErrorLogRepository repo;
    public ErrorLogService(ApiErrorLogRepository repo){ this.repo = repo; }

    public ResponseEntity<PageResponse<ErrorLogRowDto>> search(
            String typeLike, String messageLike, String clientLike, String endpointLike, String ipLike,
            java.time.LocalDateTime from, java.time.LocalDateTime to,
            int page, int size, String sort) {

        Sort sortBy = (sort==null||sort.isBlank()) ? Sort.by(Sort.Direction.DESC, "createdAt")
                : Sort.by(parseSort(sort));
        Pageable pageable = PageRequest.of(Math.max(page,0), Math.min(Math.max(size,1), 200), sortBy);

        Specification<ApiErrorLog> spec = ErrorLogSpecifications.build(
                typeLike, messageLike, clientLike, endpointLike, ipLike, from, to);

        Page<ApiErrorLog> p = repo.findAll(spec, pageable);
        List<ErrorLogRowDto> content = p.stream().map(ErrorLogMapper::toRow).toList();
        var body = new PageResponse<>(content, p.getNumber(), p.getSize(),
                p.getTotalElements(), p.getTotalPages(), p.isFirst(), p.isLast());
        return ResponseEntity.ok(body);
    }

    public ResponseEntity<ErrorLogRowDto> getById(Integer id){
        return repo.findById(id)
                .map(ErrorLogMapper::toRow)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<ErrorLogRowDto> create(CreateErrorLogRequest req){
        var saved = repo.save(ErrorLogMapper.toEntity(req));
        return ResponseEntity.ok(ErrorLogMapper.toRow(saved));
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
