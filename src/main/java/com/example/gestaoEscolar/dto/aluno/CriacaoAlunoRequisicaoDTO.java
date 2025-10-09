package com.example.gestaoEscolar.dto.aluno;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CriacaoAlunoRequisicaoDTO(
         @NotBlank(message = "Nome inválido!")
                 String nome,

         @Email(message = "Email inválido!")
                 String email,

         @NotBlank(message = "Matrícula inválida!")
                 String matricula,

         @Past(message = "Insira uma data de nascimento válida!")
         LocalDate dataNascimento
) {
}
