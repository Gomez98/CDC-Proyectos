package gob.cdc.syncservice.repository;

import gob.cdc.syncservice.domain.entity.MaestroCambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface MaestroCambioRepository
        extends JpaRepository<MaestroCambio, Long>, JpaSpecificationExecutor<MaestroCambio> {

    Optional<MaestroCambio> findTopByOrderByVersionDesc();
    Optional<MaestroCambio> findTopByOrderByFechaCambioDesc();
}
