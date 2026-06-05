package br.com.fiap.orbitguard.dto.request;

import br.com.fiap.orbitguard.enums.TipoSensor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SensorIoTRequest(

        @NotBlank(message = "O nome do sensor é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @NotBlank(message = "O código de identificação é obrigatório")
        @Size(max = 80, message = "O código de identificação deve ter no máximo 80 caracteres")
        String codigoIdentificacao,

        @NotNull(message = "O tipo do sensor é obrigatório")
        TipoSensor tipoSensor,

        @Size(max = 150, message = "O local de instalação deve ter no máximo 150 caracteres")
        String localInstalacao,

        Boolean ativo,

        @NotNull(message = "O ID da região monitorada é obrigatório")
        Long regiaoMonitoradaId
) {
}