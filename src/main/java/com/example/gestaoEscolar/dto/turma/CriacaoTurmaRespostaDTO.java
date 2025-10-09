package com.example.gestaoEscolar.dto.turma;

public record CriacaoTurmaRespostaDTO(
         int id,
         String nome,
         int idCurso,
         int idProfessor
) {
}
