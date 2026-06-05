package br.com.fiap.orbitguard.entity;

import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.StatusAlerta;
import br.com.fiap.orbitguard.enums.TipoRisco;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_ALERTA_RISCO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertaRisco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ALERTA")
    private Long id;

    @Column(name = "TITULO", nullable = false, length = 120)
    private String titulo;

    @Column(name = "DESCRICAO", nullable = false, length = 600)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_RISCO", nullable = false, length = 30)
    private TipoRisco tipoRisco;

    @Enumerated(EnumType.STRING)
    @Column(name = "NIVEL_RISCO", nullable = false, length = 20)
    private NivelRisco nivelRisco;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS_ALERTA", nullable = false, length = 30)
    private StatusAlerta statusAlerta = StatusAlerta.ABERTO;

    @Column(name = "SCORE_RISCO", precision = 5, scale = 2)
    private BigDecimal scoreRisco;

    @Column(name = "RECOMENDACAO", length = 600)
    private String recomendacao;

    @Column(name = "DATA_CRIACAO", nullable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "DATA_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @ManyToOne
    @JoinColumn(name = "ID_REGIAO", nullable = false)
    private RegiaoMonitorada regiaoMonitorada;

    @PrePersist
    public void prePersist() {
        if (this.dataCriacao == null) {
            this.dataCriacao = LocalDateTime.now();
        }

        if (this.statusAlerta == null) {
            this.statusAlerta = StatusAlerta.ABERTO;
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.dataAtualizacao = LocalDateTime.now();
    }
}