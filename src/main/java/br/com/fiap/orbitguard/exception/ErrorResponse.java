package br.com.fiap.orbitguard.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        LocalDateTime timestamp,
        Integer status,
        String erro,
        String mensagem,
        String path,
        List<String> detalhes
) {
}