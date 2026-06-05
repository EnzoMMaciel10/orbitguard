package br.com.fiap.orbitguard.entity;

import br.com.fiap.orbitguard.enums.TipoRecurso;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_RECURSO_ABRIGO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecursoAbrigo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_RECURSO")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_RECURSO", nullable = false, length = 30)
    private TipoRecurso tipoRecurso;

    @Column(name = "NOME", nullable = false, length = 100)
    private String nome;

    @Column(name = "QUANTIDADE_TOTAL", nullable = false)
    private Integer quantidadeTotal;

    @Column(name = "QUANTIDADE_DISPONIVEL", nullable = false)
    private Integer quantidadeDisponivel;

    @Column(name = "UNIDADE_MEDIDA", nullable = false, length = 30)
    private String unidadeMedida;

    @Column(name = "DATA_ATUALIZACAO", nullable = false)
    private LocalDateTime dataAtualizacao = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "ID_ABRIGO", nullable = false)
    private Abrigo abrigo;

    @PrePersist
    public void prePersist() {
        if (this.dataAtualizacao == null) {
            this.dataAtualizacao = LocalDateTime.now();
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.dataAtualizacao = LocalDateTime.now();
    }
}