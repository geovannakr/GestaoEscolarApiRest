package com.example.gestaoEscolar.mapper;

import com.example.gestaoEscolar.dto.curso.CriacaoCursoRequisicaoDTO;
import com.example.gestaoEscolar.dto.curso.CriacaoCursoRespostaDTO;
import com.example.gestaoEscolar.model.Curso;
import org.springframework.stereotype.Component;

@Component
public class CursoMapper {

    public Curso paraEntidade(CriacaoCursoRequisicaoDTO requisicaoDto){
        return new Curso(requisicaoDto.nome(), requisicaoDto.codigo());
    }

    public CriacaoCursoRespostaDTO paraRespostaDto(Curso curso){
        return new CriacaoCursoRespostaDTO(curso.getId(), curso.getNome(), curso.getCodigo());
    }

    public Curso paraUpdate(CriacaoCursoRequisicaoDTO requisicaoDto, Curso curso){

        if(!requisicaoDto.nome().equals(curso.getNome()) && requisicaoDto.nome() != null){
            curso.setNome(requisicaoDto.nome());
        }

        if(!requisicaoDto.codigo().equals(curso.getCodigo()) && requisicaoDto.codigo() != null){
            curso.setCodigo(requisicaoDto.codigo());
        }

        return curso;
    }
}
