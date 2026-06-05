package br.com.fiap.orbitguard.dto.request;

import br.com.fiap.orbitguard.enums.TipoRecurso;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RecursoAbrigoRequest(

        @NotNull(message = "O tipo do recurso é obrigatório")
        TipoRecurso tipoRecurso,

        @NotBlank(message = "O nome do recurso é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @NotNull(message = "A quantidade total é obrigatória")
        @Min(value = 0, message = "A quantidade total não pode ser negativa")
        Integer quantidadeTotal,

        @NotNull(message = "A quantidade disponível é obrigatória")
        @Min(value = 0, message = "A quantidade disponível não pode ser negativa")
        Integer quantidadeDisponivel,

        @NotBlank(message = "A unidade de medida é obrigatória")
        @Size(max = 30, message = "A unidade de medida deve ter no máximo 30 caracteres")
        String unidadeMedida,

        @NotNull(message = "O ID do abrigo é obrigatório")
        Long abrigoId
) {
}