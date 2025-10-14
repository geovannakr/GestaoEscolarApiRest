package com.example.gestaoEscolar.dto.turma;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record CriacaoTurmaRequisicaoDTO(
        @NotBlank(message = "Nome inválido!")
        String nome,
        @Positive(message = "IdCurso inválido!")
        int idCurso,
        @Positive(message = "IdProfessor inválido!")
        int idProfessor,

        @NotEmpty(message="Lista inválida!")
        List<Integer> idsAlunos
) {
}
