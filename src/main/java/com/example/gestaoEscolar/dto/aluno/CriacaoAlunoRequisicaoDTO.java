package com.example.gestaoEscolar.dto.aluno;

import java.time.LocalDate;

public record CriacaoAlunoRequisicaoDTO(
         String nome,
         String email,
         String matricula,
         LocalDate dataNascimento
) {
}
