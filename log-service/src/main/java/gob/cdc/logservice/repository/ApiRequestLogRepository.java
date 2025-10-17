package gob.cdc.logservice.repository;

import gob.cdc.logservice.domain.entity.ApiRequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ApiRequestLogRepository extends JpaRepository<ApiRequestLog, Integer>, JpaSpecificationExecutor<ApiRequestLog> {
}