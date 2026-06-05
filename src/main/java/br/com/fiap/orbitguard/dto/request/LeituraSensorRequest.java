package br.com.fiap.orbitguard.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record LeituraSensorRequest(

        @DecimalMin(value = "-50.0", message = "A temperatura não pode ser menor que -50°C")
        @DecimalMax(value = "80.0", message = "A temperatura não pode ser maior que 80°C")
        BigDecimal temperatura,

        @DecimalMin(value = "0.0", message = "A umidade não pode ser menor que 0%")
        @DecimalMax(value = "100.0", message = "A umidade não pode ser maior que 100%")
        BigDecimal umidade,

        @DecimalMin(value = "0.0", message = "O nível de água não pode ser menor que 0")
        BigDecimal nivelAgua,

        @DecimalMin(value = "0.0", message = "A chuva em mm não pode ser menor que 0")
        BigDecimal chuvaMm,

        @DecimalMin(value = "0.0", message = "A qualidade do ar não pode ser menor que 0")
        @DecimalMax(value = "500.0", message = "A qualidade do ar não pode ser maior que 500")
        BigDecimal qualidadeAr,

        Boolean fumacaDetectada,

        @NotNull(message = "O ID do sensor é obrigatório")
        Long sensorId
) {
}