package com.example.gestaoEscolar.dto.professor;

import jakarta.validation.constraints.NotBlank;

public record CriacaoProfessorRequisicaoDTO(
        @NotBlank(message = "Nome inválido!")
        String nome,
         @NotBlank(message = "Email inválido!")
         String email,
         @NotBlank(message = "Disciplina inválida!")
         String disciplina
) {
}
