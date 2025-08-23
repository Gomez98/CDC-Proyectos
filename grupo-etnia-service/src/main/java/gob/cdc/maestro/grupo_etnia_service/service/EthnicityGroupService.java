package gob.cdc.maestro.grupo_etnia_service.service;

import gob.cdc.maestro.grupo_etnia_service.web.dto.EthnicGroupRequest;
import gob.cdc.maestro.grupo_etnia_service.web.dto.EthnicityGroupResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EthnicityGroupService {
    Page<EthnicityGroupResponse> list(String q, Pageable pageable);
    EthnicityGroupResponse get(Long id);
    EthnicityGroupResponse create(EthnicGroupRequest req);
    EthnicityGroupResponse update(Long id, EthnicGroupRequest req);
    void delete(Long id);
}
