package br.com.fiap.orbitguard.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AbrigoRequest(

        @NotBlank(message = "O nome do abrigo é obrigatório")
        @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres")
        String nome,

        @NotBlank(message = "O responsável é obrigatório")
        @Size(max = 100, message = "O responsável deve ter no máximo 100 caracteres")
        String responsavel,

        @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
        String telefone,

        @NotNull(message = "A capacidade total é obrigatória")
        @Min(value = 1, message = "A capacidade total deve ser maior que zero")
        Integer capacidadeTotal,

        @NotNull(message = "A quantidade de vagas disponíveis é obrigatória")
        @Min(value = 0, message = "As vagas disponíveis não podem ser negativas")
        Integer vagasDisponiveis,

        Boolean ativo,

        @Size(max = 255, message = "O logradouro deve ter no máximo 255 caracteres")
        String logradouro,

        @Size(max = 20, message = "O número deve ter no máximo 20 caracteres")
        String numero,

        @Size(max = 80, message = "O bairro deve ter no máximo 80 caracteres")
        String bairro,

        @Size(max = 80, message = "A cidade deve ter no máximo 80 caracteres")
        String cidade,

        @Size(max = 2, message = "O estado deve ter no máximo 2 caracteres")
        String estado,

        @Size(max = 20, message = "O CEP deve ter no máximo 20 caracteres")
        String cep,

        @NotNull(message = "O ID da região monitorada é obrigatório")
        Long regiaoMonitoradaId
) {
}