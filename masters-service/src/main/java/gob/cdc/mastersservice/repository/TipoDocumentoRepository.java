package gob.cdc.mastersservice.repository;

import gob.cdc.mastersservice.domain.entity.TipoDocumento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoDocumentoRepository extends JpaRepository<TipoDocumento, Integer> {}