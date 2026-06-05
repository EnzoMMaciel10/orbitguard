package br.com.fiap.orbitguard.dto.request;

import br.com.fiap.orbitguard.enums.TipoRisco;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record RegiaoMonitoradaRequest(

        @NotBlank(message = "O nome da região é obrigatório.")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
        String nome,

        @NotBlank(message = "A cidade é obrigatória.")
        @Size(max = 80, message = "A cidade deve ter no máximo 80 caracteres.")
        String cidade,

        @NotBlank(message = "O estado é obrigatório.")
        @Size(min = 2, max = 2, message = "O estado deve conter exatamente 2 caracteres.")
        String estado,

        @Size(max = 80, message = "O bairro deve ter no máximo 80 caracteres.")
        String bairro,

        BigDecimal latitude,

        BigDecimal longitude,

        @NotNull(message = "O tipo de risco principal é obrigatório.")
        TipoRisco tipoRiscoPrincipal,

        @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres.")
        String descricao,

        Boolean ativa
) {
}