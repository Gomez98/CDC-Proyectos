package gob.cdc.logservice.repository;

import gob.cdc.logservice.domain.entity.ApiErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ApiErrorLogRepository
        extends JpaRepository<ApiErrorLog, Integer>, JpaSpecificationExecutor<ApiErrorLog> {}
