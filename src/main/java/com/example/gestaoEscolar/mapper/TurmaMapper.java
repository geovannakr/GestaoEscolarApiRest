package com.example.gestaoEscolar.mapper;

import com.example.gestaoEscolar.dto.turma.CriacaoTurmaRequisicaoDTO;
import com.example.gestaoEscolar.dto.turma.CriacaoTurmaRespostaDTO;
import com.example.gestaoEscolar.model.Turma;
import org.springframework.stereotype.Component;

@Component
public class TurmaMapper {

    public Turma paraEntidade(CriacaoTurmaRequisicaoDTO requisicaoDto){
        return new Turma(requisicaoDto.nome(), requisicaoDto.idCurso(), requisicaoDto.idProfessor());
    }

    public CriacaoTurmaRespostaDTO paraRespostaDto(Turma turma){
        return new CriacaoTurmaRespostaDTO(turma.getId(), turma.getNome(), turma.getIdCurso(), turma.getIdProfessor());
    }

    public Turma paraUpdate(CriacaoTurmaRequisicaoDTO requisicaoDTO, Turma turma){

        if(!requisicaoDTO.nome().equals(turma.getNome()) && requisicaoDTO.nome() != null){
            turma.setNome(requisicaoDTO.nome());
        }

        if(requisicaoDTO.idCurso() != turma.getIdCurso() && requisicaoDTO.idCurso() != 0){
            turma.setIdCurso(requisicaoDTO.idCurso());
        }

        if(requisicaoDTO.idProfessor() != turma.getIdProfessor() && requisicaoDTO.idProfessor() != 0){
            turma.setIdProfessor(requisicaoDTO.idProfessor());
        }
        return turma;
    }
}
