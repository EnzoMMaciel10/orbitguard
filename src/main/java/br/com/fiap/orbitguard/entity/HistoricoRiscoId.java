package br.com.fiap.orbitguard.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class HistoricoRiscoId implements Serializable {

    @Column(name = "ID_REGIAO")
    private Long regiaoId;

    @Column(name = "DATA_HORA_CALCULO")
    private LocalDateTime dataHoraCalculo;
}