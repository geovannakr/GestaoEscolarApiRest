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
        return new CriacaoTurmaRespostaDTO(turma.getId(), turma.getNome(), turma.getCursoId(), turma.getProfessorId());
    }

    public Turma paraUpdate(CriacaoTurmaRequisicaoDTO requisicaoDto, Turma turma){

        if(!requisicaoDto.nome().equals(turma.getNome()) && requisicaoDto.nome() != null){
            turma.setNome(requisicaoDto.nome());
        }

        if(requisicaoDto.idCurso() != turma.getCursoId() && requisicaoDto.idCurso() != 0){
            turma.setCursoId(requisicaoDto.idCurso());
        }

        if(requisicaoDto.idProfessor() != turma.getProfessorId() && requisicaoDto.idProfessor() != 0){
            turma.setProfessorId(requisicaoDto.idProfessor());
        }
        return turma;
    }
}
