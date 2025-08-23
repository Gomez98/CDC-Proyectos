package gob.cdc.maestro.grupo_etnia_service.service.impl;

import gob.cdc.maestro.grupo_etnia_service.domain.EthnicityGroup;
import gob.cdc.maestro.grupo_etnia_service.exception.DuplicateResourceException;
import gob.cdc.maestro.grupo_etnia_service.exception.EthnicityGroupNotFoundException;
import gob.cdc.maestro.grupo_etnia_service.repository.EthnicityGroupRepository;
import gob.cdc.maestro.grupo_etnia_service.service.EthnicityGroupService;
import gob.cdc.maestro.grupo_etnia_service.web.dto.EthnicGroupRequest;
import gob.cdc.maestro.grupo_etnia_service.web.dto.EthnicityGroupResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EthnicityGroupServiceImpl implements EthnicityGroupService {

    private final EthnicityGroupRepository repo;

    @Override
    @Transactional(readOnly = true)
    public Page<EthnicityGroupResponse> list(String q, Pageable pageable) {
        var page = (q == null || q.isBlank())
                ? repo.findAll(pageable)
                : repo.findByDescriptionContainingIgnoreCase(q.trim(), pageable);
        return page.map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public EthnicityGroupResponse get(Long id) {
        EthnicityGroup g = repo.findById(id).orElseThrow(() -> new EthnicityGroupNotFoundException(id));
        return toResponse(g);
    }

    @Override
    @Transactional
    public EthnicityGroupResponse create(EthnicGroupRequest req) {
        if (repo.existsByDescriptionIgnoreCase(req.description().trim())) {
            throw new DuplicateResourceException("Ya existe un grupo con esa descripción");
        }
        EthnicityGroup g = EthnicityGroup.builder()
                .description(req.description().trim())
                .build();
        return toResponse(repo.save(g));
    }

    @Override
    @Transactional
    public EthnicityGroupResponse update(Long id, EthnicGroupRequest req) {
        EthnicityGroup g = repo.findById(id).orElseThrow(() -> new EthnicityGroupNotFoundException(id));
        if (repo.existsByDescriptionIgnoreCaseAndIdNot(req.description().trim(), id)) {
            throw new DuplicateResourceException("Ya existe otro grupo con esa descripción");
        }
        g.setDescription(req.description().trim());
        return toResponse(repo.save(g));
    }

    @Override
    @Transactional
    public void delete(Long id) {

    }

    private EthnicityGroupResponse toResponse(EthnicityGroup g) {
        return new EthnicityGroupResponse(g.getId(), g.getDescription());
    }
}
