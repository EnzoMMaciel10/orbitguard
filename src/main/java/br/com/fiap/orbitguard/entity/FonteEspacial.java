package br.com.fiap.orbitguard.entity;

import br.com.fiap.orbitguard.enums.TipoFonteEspacial;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_FONTE_ESPACIAL")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FonteEspacial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_FONTE_ESPACIAL")
    private Long id;

    @Column(name = "NOME", nullable = false, length = 100)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_FONTE", nullable = false, length = 40)
    private TipoFonteEspacial tipoFonteEspacial;

    @Column(name = "URL_BASE", length = 300)
    private String urlBase;

    @Column(name = "DESCRICAO", length = 500)
    private String descricao;

    @Column(name = "ATIVA", nullable = false)
    private Boolean ativa = true;

    @Column(name = "DATA_CADASTRO", nullable = false)
    private LocalDateTime dataCadastro = LocalDateTime.now();
}