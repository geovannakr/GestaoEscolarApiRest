package com.example.gestaoEscolar.mapper;

import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRequisicaoDTO;
import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRespostaDTO;
import com.example.gestaoEscolar.model.Aluno;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {
    public Aluno paraEntidade(CriacaoAlunoRequisicaoDTO requisicaoDto){
        return new Aluno(requisicaoDto.nome(), requisicaoDto.email(), requisicaoDto.matricula(), requisicaoDto.dataNascimento());
    }

    public CriacaoAlunoRespostaDTO paraRespostaDto(Aluno aluno){
        return new CriacaoAlunoRespostaDTO(aluno.getId(), aluno.getNome(), aluno.getEmail(), aluno.getMatricula(), aluno.getDataNascimento());
    }

    public Aluno paraUpdate(CriacaoAlunoRequisicaoDTO requisicaoDto, Aluno aluno){
        if(!requisicaoDto.nome().equals(aluno.getNome()) && requisicaoDto.nome() != null){
            aluno.setNome(requisicaoDto.nome());
        }

        if(!requisicaoDto.email().equals(aluno.getEmail()) && requisicaoDto.email() != null){
            aluno.setEmail(requisicaoDto.email());
        }

        if(!requisicaoDto.matricula().equals(aluno.getMatricula()) && requisicaoDto.matricula() != null){
            aluno.setMatricula(requisicaoDto.matricula());
        }

        if(!requisicaoDto.dataNascimento().equals(aluno.getDataNascimento()) && requisicaoDto.dataNascimento() != null){
            aluno.setDataNascimento(requisicaoDto.dataNascimento());
        }
        return aluno;
    }
}
