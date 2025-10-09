package com.example.gestaoEscolar.dto.curso;

import jakarta.validation.constraints.NotBlank;

public record CriacaoCursoRequisicaoDTO(
        @NotBlank(message = "Nome inválido!")
        String nome,
         @NotBlank(message = "Código inválido!")
         String codigo
) {
}
