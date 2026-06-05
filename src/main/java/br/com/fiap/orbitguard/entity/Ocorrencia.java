package br.com.fiap.orbitguard.entity;

import br.com.fiap.orbitguard.enums.StatusOcorrencia;
import br.com.fiap.orbitguard.enums.TipoOcorrencia;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_OCORRENCIA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ocorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_OCORRENCIA")
    private Long id;

    @Column(name = "TITULO", nullable = false, length = 120)
    private String titulo;

    @Column(name = "DESCRICAO", nullable = false, length = 600)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_OCORRENCIA", nullable = false, length = 30)
    private TipoOcorrencia tipoOcorrencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS_OCORRENCIA", nullable = false, length = 30)
    private StatusOcorrencia statusOcorrencia = StatusOcorrencia.REGISTRADA;

    @Column(name = "DATA_REGISTRO", nullable = false)
    private LocalDateTime dataRegistro = LocalDateTime.now();

    @Column(name = "DATA_ATUALIZACAO")
    private LocalDateTime dataAtualizacao;

    @ManyToOne
    @JoinColumn(name = "ID_USUARIO", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "ID_REGIAO", nullable = false)
    private RegiaoMonitorada regiaoMonitorada;

    @ManyToOne
    @JoinColumn(name = "ID_ALERTA")
    private AlertaRisco alertaRisco;

    @PrePersist
    public void prePersist() {
        this.dataRegistro = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.dataAtualizacao = LocalDateTime.now();
    }
}