package com.example.gestaoEscolar.mapper;

import com.example.gestaoEscolar.dto.nota.CriacaoNotaRequisicaoDTO;
import com.example.gestaoEscolar.dto.nota.CriacaoNotaRespostaDTO;
import com.example.gestaoEscolar.model.Nota;
import org.springframework.stereotype.Component;

@Component
public class NotaMapper {

    public Nota paraEntidade(CriacaoNotaRequisicaoDTO requisicaoDto){
        return new Nota(requisicaoDto.alunoId(), requisicaoDto.aulaId(), requisicaoDto.valor());
    }

    public CriacaoNotaRespostaDTO paraRespostaDto(Nota nota){
        return new CriacaoNotaRespostaDTO(nota.getId(), nota.getAlunoId(), nota.getAulaId(), nota.getValor());
    }

    public Nota paraUpate(Nota nota, CriacaoNotaRequisicaoDTO requisicaoDto){
        if(requisicaoDto.alunoId() != nota.getAlunoId()){
            nota.setAlunoId(requisicaoDto.alunoId());
        }

        if(requisicaoDto.aulaId() != nota.getAulaId()){
            nota.setAulaId(requisicaoDto.aulaId());
        }

        if(requisicaoDto.valor() != nota.getValor()){
            nota.setValor(requisicaoDto.valor());
        }

        return nota;
    }
}
