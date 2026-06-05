package br.com.fiap.orbitguard.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_LEITURA_SENSOR")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeituraSensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_LEITURA")
    private Long id;

    @Column(name = "TEMPERATURA", precision = 5, scale = 2)
    private BigDecimal temperatura;

    @Column(name = "UMIDADE", precision = 5, scale = 2)
    private BigDecimal umidade;

    @Column(name = "NIVEL_AGUA", precision = 5, scale = 2)
    private BigDecimal nivelAgua;

    @Column(name = "CHUVA_MM", precision = 6, scale = 2)
    private BigDecimal chuvaMm;

    @Column(name = "QUALIDADE_AR", precision = 5, scale = 2)
    private BigDecimal qualidadeAr;

    @Column(name = "FUMACA_DETECTADA", nullable = false)
    private Boolean fumacaDetectada = false;

    @Column(name = "DATA_LEITURA", nullable = false)
    private LocalDateTime dataLeitura;

    @ManyToOne
    @JoinColumn(name = "ID_SENSOR", nullable = false)
    private SensorIoT sensor;

    @PrePersist
    public void prePersist() {
        if (this.dataLeitura == null) {
            this.dataLeitura = LocalDateTime.now();
        }

        if (this.fumacaDetectada == null) {
            this.fumacaDetectada = false;
        }
    }
}