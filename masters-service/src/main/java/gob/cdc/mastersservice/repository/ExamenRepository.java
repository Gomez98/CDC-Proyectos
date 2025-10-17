package gob.cdc.mastersservice.repository;

import gob.cdc.mastersservice.domain.entity.Examen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamenRepository extends JpaRepository<Examen, Integer> {}
