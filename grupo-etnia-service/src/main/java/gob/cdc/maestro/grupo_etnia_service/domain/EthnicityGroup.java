package gob.cdc.maestro.grupo_etnia_service.domain;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "grupo_etnia")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EthnicityGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String description;
}