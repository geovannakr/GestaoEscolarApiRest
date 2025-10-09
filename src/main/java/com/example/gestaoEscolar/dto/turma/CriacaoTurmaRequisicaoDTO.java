package com.example.gestaoEscolar.dto.turma;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CriacaoTurmaRequisicaoDTO(
        @NotBlank(message = "Nome inválido!")
        String nome,
        @Positive(message = "IdCurso inválido!")
        int idCurso,
        @Positive(message = "IdProfessor inválido!")
        int idProfessor
) {
}
