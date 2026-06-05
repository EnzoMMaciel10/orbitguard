package br.com.fiap.orbitguard.dto.request;

import br.com.fiap.orbitguard.enums.StatusOcorrencia;
import br.com.fiap.orbitguard.enums.TipoOcorrencia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record OcorrenciaRequest(

        @NotBlank(message = "O título da ocorrência é obrigatório")
        @Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
        String titulo,

        @NotBlank(message = "A descrição da ocorrência é obrigatória")
        @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
        String descricao,

        @NotNull(message = "O tipo da ocorrência é obrigatório")
        TipoOcorrencia tipoOcorrencia,

        StatusOcorrencia statusOcorrencia,

        @NotNull(message = "O ID do usuário é obrigatório")
        Long usuarioId,

        @NotNull(message = "O ID da região monitorada é obrigatório")
        Long regiaoMonitoradaId,

        Long alertaRiscoId
) {
}