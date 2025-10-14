package com.example.gestaoEscolar.service;

import com.example.gestaoEscolar.dto.aula.CriacaoAulaRequisicaoDTO;
import com.example.gestaoEscolar.dto.aula.CriacaoAulaRespostaDTO;
import com.example.gestaoEscolar.mapper.AulaMapper;
import com.example.gestaoEscolar.model.Aula;
import com.example.gestaoEscolar.model.AulaResposta;
import com.example.gestaoEscolar.repository.AulaDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class AulaService {

    private AulaDAO repository;
    private AulaMapper mapper;

    public AulaService(AulaDAO repository, AulaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<CriacaoAulaRespostaDTO> listarAulas() throws SQLException {
        return repository.listarAulas().stream()
                .map(mapper::paraRespostaDto)
                .toList();
    }

    public CriacaoAulaRespostaDTO buscarAulaPorId(int id) throws SQLException{
        AulaResposta aula = repository.buscarAulaPorIdResposta(id);

        if(aula == null){
            throw new RuntimeException("Aula não existe!");
        }

        return mapper.paraRespostaDto(aula);
    }

    public CriacaoAulaRespostaDTO criar(CriacaoAulaRequisicaoDTO requisicaoDTO) throws SQLException{
        Aula aula = repository.criar(mapper.paraEntidade(requisicaoDTO));
        return mapper.paraRespostaDto(repository.buscarAulaPorIdResposta(aula.getId()));
    }

    public CriacaoAulaRespostaDTO atualizar(int id, CriacaoAulaRequisicaoDTO requisicaoDTO) throws SQLException{
        Aula aula = repository.buscarAulaPorId(id);

        if(aula == null){
            throw new RuntimeException("Aula não existe!");
        }

        Aula newAula = mapper.paraUpdate(requisicaoDTO, aula);
        repository.atualizar(id, newAula);
        return mapper.paraRespostaDto(repository.buscarAulaPorIdResposta(id));
    }

    public void excluir(int id) throws SQLException{
        Aula aula = repository.buscarAulaPorId(id);

        if(aula == null){
            throw new RuntimeException("Aula não existe!");
        }

        repository.excluir(id);
    }
}