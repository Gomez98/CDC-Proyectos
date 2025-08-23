package gob.cdc.maestro.grupo_etnia_service.repository;

import gob.cdc.maestro.grupo_etnia_service.domain.EthnicityGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EthnicityGroupRepository extends JpaRepository<EthnicityGroup, Long> {
    Page<EthnicityGroup> findByDescriptionContainingIgnoreCase(String trim, Pageable pageable);

    boolean existsByDescriptionIgnoreCase(String trim);

    boolean existsByDescriptionIgnoreCaseAndIdNot(String trim, Long id);
}
