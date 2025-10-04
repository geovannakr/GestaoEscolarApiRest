package com.example.gestaoEscolar.mapper;

import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRequisicaoDTO;
import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRespostaDTO;
import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRequisicaoDTO;
import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRespostaDTO;
import com.example.gestaoEscolar.model.Aluno;
import com.example.gestaoEscolar.model.Professor;
import org.springframework.stereotype.Component;

@Component
public class ProfessorMapper {

    public Professor paraEntidade(CriacaoProfessorRequisicaoDTO requisicaoDto){
        return new Professor(requisicaoDto.nome(), requisicaoDto.email(), requisicaoDto.disciplina());
    }

    public CriacaoProfessorRespostaDTO paraRespostaDto(Professor professor){
        return new CriacaoProfessorRespostaDTO(professor.getId(), professor.getNome(), professor.getEmail(), professor.getDisciplina());
    }

    public Professor paraUpdate(CriacaoProfessorRequisicaoDTO requisicaoDto, Professor professor){
        if(!requisicaoDto.nome().equals(professor.getNome()) && requisicaoDto.nome() != null){
            professor.setNome(requisicaoDto.nome());
        }

        if(!requisicaoDto.email().equals(professor.getEmail()) && requisicaoDto.email() != null){
            professor.setEmail(requisicaoDto.email());
        }

        if(!requisicaoDto.disciplina().equals(professor.getDisciplina()) && requisicaoDto.disciplina() != null){
            professor.setDisciplina(requisicaoDto.disciplina());
        }

        return professor;
    }
}
