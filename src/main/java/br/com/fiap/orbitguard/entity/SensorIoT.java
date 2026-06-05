package br.com.fiap.orbitguard.entity;

import br.com.fiap.orbitguard.enums.TipoSensor;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "TB_SENSOR_IOT")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SensorIoT {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SENSOR")
    private Long id;

    @Column(name = "NOME", nullable = false, length = 100)
    private String nome;

    @Column(name = "CODIGO_IDENTIFICACAO", nullable = false, unique = true, length = 80)
    private String codigoIdentificacao;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_SENSOR", nullable = false, length = 30)
    private TipoSensor tipoSensor;

    @Column(name = "LOCAL_INSTALACAO", length = 150)
    private String localInstalacao;

    @Column(name = "ATIVO", nullable = false)
    private Boolean ativo = true;

    @Column(name = "DATA_INSTALACAO", nullable = false)
    private LocalDateTime dataInstalacao;

    @ManyToOne
    @JoinColumn(name = "ID_REGIAO", nullable = false)
    private RegiaoMonitorada regiaoMonitorada;

    @PrePersist
    public void prePersist() {
        if (this.dataInstalacao == null) {
            this.dataInstalacao = LocalDateTime.now();
        }

        if (this.ativo == null) {
            this.ativo = true;
        }
    }
}