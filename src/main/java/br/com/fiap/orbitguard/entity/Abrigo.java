package br.com.fiap.orbitguard.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_ABRIGO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Abrigo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ABRIGO")
    private Long id;

    @Column(name = "NOME", nullable = false, length = 120)
    private String nome;

    @Column(name = "RESPONSAVEL", nullable = false, length = 100)
    private String responsavel;

    @Column(name = "TELEFONE", length = 20)
    private String telefone;

    @Column(name = "CAPACIDADE_TOTAL", nullable = false)
    private Integer capacidadeTotal;

    @Column(name = "VAGAS_DISPONIVEIS", nullable = false)
    private Integer vagasDisponiveis;

    @Column(name = "ATIVO", nullable = false)
    private Boolean ativo = true;

    @Embedded
    private Endereco endereco;

    @Column(name = "DATA_CADASTRO", nullable = false)
    private LocalDateTime dataCadastro;

    @ManyToOne
    @JoinColumn(name = "ID_REGIAO", nullable = false)
    private RegiaoMonitorada regiaoMonitorada;

    @PrePersist
    public void prePersist() {
        if (this.dataCadastro == null) {
            this.dataCadastro = LocalDateTime.now();
        }

        if (this.ativo == null) {
            this.ativo = true;
        }
    }
}