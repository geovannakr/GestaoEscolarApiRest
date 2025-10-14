package com.example.gestaoEscolar.mapper;

import com.example.gestaoEscolar.dto.aula.CriacaoAulaRequisicaoDTO;
import com.example.gestaoEscolar.dto.aula.CriacaoAulaRespostaDTO;
import com.example.gestaoEscolar.model.Aula;
import org.springframework.stereotype.Component;

@Component
public class AulaMapper {

    public Aula paraEntidade(CriacaoAulaRequisicaoDTO requisicaoDto){
        return new Aula(requisicaoDto.turmaId(), requisicaoDto.dataHora(), requisicaoDto.assunto());
    }

    public CriacaoAulaRespostaDTO paraRespostaDto(Aula aula){
        return new CriacaoAulaRespostaDTO(aula.getId(), aula.getTurmaId(), aula.getDataHora(), aula.getAssunto());
    }

    public Aula paraUpdate(CriacaoAulaRequisicaoDTO requisicaoDto, Aula aula){

        if(requisicaoDto.turmaId() != aula.getId() && requisicaoDto.turmaId() != 0){
            aula.setTurmaId(requisicaoDto.turmaId());
        }

        if(requisicaoDto.dataHora() != aula.getDataHora() && requisicaoDto.dataHora() != null){
            aula.setDataHora(requisicaoDto.dataHora());
        }

        if(!requisicaoDto.assunto().equals(aula.getAssunto()) && requisicaoDto.assunto() != null){
            aula.setAssunto(requisicaoDto.assunto());
        }

        return aula;
    }
}
