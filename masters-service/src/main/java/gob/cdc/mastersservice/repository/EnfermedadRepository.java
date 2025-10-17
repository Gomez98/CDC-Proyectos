package gob.cdc.mastersservice.repository;

import gob.cdc.mastersservice.domain.entity.Enfermedad;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnfermedadRepository extends JpaRepository<Enfermedad, Integer> {}
