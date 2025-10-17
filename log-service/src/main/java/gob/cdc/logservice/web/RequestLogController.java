package gob.cdc.logservice.web;

import gob.cdc.logservice.service.RequestLogService;
import gob.cdc.logservice.web.dto.CreateRequestLogRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/monitor/requests")
public class RequestLogController {

    private final RequestLogService service;
    public RequestLogController(RequestLogService service){ this.service = service; }

    @GetMapping
    public ResponseEntity<?> search(
            @RequestParam(required=false, name="client") String clientLike,
            @RequestParam(required=false) String method,
            @RequestParam(required=false) String endpoint,
            @RequestParam(required=false) String status,
            @RequestParam(required=false) String ip,
            @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE_TIME) LocalDateTime to,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size,
            @RequestParam(required=false) String sort // "createdAt,desc;endpoint,asc"
    ){
        return service.search(clientLike, method, endpoint, status, ip, from, to, page, size, sort);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Integer id){ return service.getById(id); }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateRequestLogRequest req){ return service.create(req); }
}

