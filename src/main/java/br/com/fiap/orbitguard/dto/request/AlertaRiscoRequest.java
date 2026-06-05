package br.com.fiap.orbitguard.dto.request;

import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.StatusAlerta;
import br.com.fiap.orbitguard.enums.TipoRisco;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record AlertaRiscoRequest(

        @NotBlank(message = "O título do alerta é obrigatório")
        @Size(max = 120, message = "O título deve ter no máximo 120 caracteres")
        String titulo,

        @NotBlank(message = "A descrição do alerta é obrigatória")
        @Size(max = 600, message = "A descrição deve ter no máximo 600 caracteres")
        String descricao,

        @NotNull(message = "O tipo de risco é obrigatório")
        TipoRisco tipoRisco,

        @NotNull(message = "O nível de risco é obrigatório")
        NivelRisco nivelRisco,

        StatusAlerta statusAlerta,

        @DecimalMin(value = "0.0", message = "O score de risco não pode ser menor que 0")
        @DecimalMax(value = "100.0", message = "O score de risco não pode ser maior que 100")
        BigDecimal scoreRisco,

        @Size(max = 600, message = "A recomendação deve ter no máximo 600 caracteres")
        String recomendacao,

        @NotNull(message = "O ID da região monitorada é obrigatório")
        Long regiaoMonitoradaId
) {
}