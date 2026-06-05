package br.com.fiap.orbitguard.dto.request;

import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.TipoRisco;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record HistoricoRiscoRequest(

        @NotNull(message = "O ID da região monitorada é obrigatório")
        Long regiaoMonitoradaId,

        Long fonteEspacialId,

        LocalDateTime dataHoraCalculo,

        @NotNull(message = "O tipo de risco é obrigatório")
        TipoRisco tipoRisco,

        @NotNull(message = "O nível de risco é obrigatório")
        NivelRisco nivelRisco,

        @NotNull(message = "O score de risco é obrigatório")
        @DecimalMin(value = "0.00", message = "O score de risco deve ser maior ou igual a 0")
        @DecimalMax(value = "100.00", message = "O score de risco deve ser menor ou igual a 100")
        BigDecimal scoreRisco,

        BigDecimal temperatura,

        BigDecimal umidade,

        BigDecimal chuvaMm,

        BigDecimal nivelAgua,

        @NotNull(message = "Informe se foi detectado foco de incêndio")
        Boolean focoIncendioDetectado,

        @Size(max = 600, message = "A recomendação deve ter no máximo 600 caracteres")
        String recomendacao
) {
}