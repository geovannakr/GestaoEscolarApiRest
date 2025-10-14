package com.example.gestaoEscolar.dto.aula;

import java.time.LocalDateTime;

public record CriacaoAulaRespostaDTO (
     int id,
     int idTurma,
     LocalDateTime dataHora,
     String assunto
){
}
