package gob.cdc.syncservice.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "TAB_interoper_Sync_MaestroCambios",
        indexes = {
                @Index(name = "idx_mc_version", columnList = "in_Version"),
                @Index(name = "idx_mc_fecha", columnList = "dt_FechaCambio")
        })
public class MaestroCambio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "in_IdCambio")
    private Long id;

    @Column(name = "dt_FechaCambio", nullable = false)
    private LocalDateTime fechaCambio;

    @Column(name = "in_Version", nullable = false)
    private Integer version;

}
