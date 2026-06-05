package br.com.fiap.orbitguard.dto.request;

import br.com.fiap.orbitguard.enums.TipoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(

        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "O e-mail deve ser válido")
        @Size(max = 120, message = "O e-mail deve ter no máximo 120 caracteres")
        String email,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, max = 255, message = "A senha deve ter entre 6 e 255 caracteres")
        String senha,

        @NotNull(message = "O tipo de usuário é obrigatório")
        TipoUsuario tipoUsuario,

        @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
        String telefone,

        Boolean ativo
) {
}