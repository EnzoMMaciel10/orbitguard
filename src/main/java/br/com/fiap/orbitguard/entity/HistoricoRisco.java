package br.com.fiap.orbitguard.entity;

import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.TipoRisco;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "TB_HISTORICO_RISCO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoricoRisco {

    @EmbeddedId
    private HistoricoRiscoId id;

    @ManyToOne
    @MapsId("regiaoId")
    @JoinColumn(name = "ID_REGIAO", nullable = false)
    private RegiaoMonitorada regiaoMonitorada;

    @ManyToOne
    @JoinColumn(name = "ID_FONTE_ESPACIAL")
    private FonteEspacial fonteEspacial;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_RISCO", nullable = false, length = 30)
    private TipoRisco tipoRisco;

    @Enumerated(EnumType.STRING)
    @Column(name = "NIVEL_RISCO", nullable = false, length = 20)
    private NivelRisco nivelRisco;

    @Column(name = "SCORE_RISCO", nullable = false, precision = 5, scale = 2)
    private BigDecimal scoreRisco;

    @Column(name = "TEMPERATURA", precision = 5, scale = 2)
    private BigDecimal temperatura;

    @Column(name = "UMIDADE", precision = 5, scale = 2)
    private BigDecimal umidade;

    @Column(name = "CHUVA_MM", precision = 6, scale = 2)
    private BigDecimal chuvaMm;

    @Column(name = "NIVEL_AGUA", precision = 5, scale = 2)
    private BigDecimal nivelAgua;

    @Column(name = "FOCO_INCENDIO_DETECTADO", nullable = false)
    private Boolean focoIncendioDetectado = false;

    @Column(name = "RECOMENDACAO", length = 600)
    private String recomendacao;
}