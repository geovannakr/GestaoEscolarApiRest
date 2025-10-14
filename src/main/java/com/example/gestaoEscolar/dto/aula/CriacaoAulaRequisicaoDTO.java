package com.example.gestaoEscolar.dto.aula;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record CriacaoAulaRequisicaoDTO (
        @NotNull(message = "O id da turma é obrigatório!")
        @Positive(message = "O id precisa ser maior que zero!")
        int turmaId,
        @NotNull(message = "A data é obrigatória!")
        LocalDateTime dataHora,
        @NotBlank(message = "O assunto é obrigatório!")
        String assunto
){
}
