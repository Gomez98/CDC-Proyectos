package gob.cdc.mastersservice.repository;

import gob.cdc.mastersservice.domain.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<Empresa,Integer> {}
