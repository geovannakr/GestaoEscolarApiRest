package com.example.gestaoEscolar.mapper;

import com.example.gestaoEscolar.dto.curso.CriacaoCursoRequisicaoDTO;
import com.example.gestaoEscolar.dto.curso.CriacaoCursoRespostaDTO;
import com.example.gestaoEscolar.model.Curso;
import org.springframework.stereotype.Component;

@Component
public class CursoMapper {

    public Curso paraEntidade(CriacaoCursoRequisicaoDTO requisicaoDTO){
        return new Curso(requisicaoDTO.nome(), requisicaoDTO.codigo());
    }

    public CriacaoCursoRespostaDTO paraRespostaDto(Curso curso){
        return new CriacaoCursoRespostaDTO(curso.getId(), curso.getNome(), curso.getCodigo());
    }

    public Curso paraUpdate(CriacaoCursoRequisicaoDTO requisicaoDTO, Curso curso){

        if(!requisicaoDTO.nome().equals(curso.getNome()) && requisicaoDTO.nome() != null){
            curso.setNome(requisicaoDTO.nome());
        }

        if(!requisicaoDTO.codigo().equals(curso.getCodigo()) && requisicaoDTO.codigo() != null){
            curso.setCodigo(requisicaoDTO.codigo());
        }

        return curso;
    }
}
