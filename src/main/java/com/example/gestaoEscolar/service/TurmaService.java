package com.example.gestaoEscolar.service;

import com.example.gestaoEscolar.dto.turma.CriacaoTurmaRequisicaoDTO;
import com.example.gestaoEscolar.dto.turma.CriacaoTurmaRespostaDTO;
import com.example.gestaoEscolar.mapper.TurmaMapper;
import com.example.gestaoEscolar.model.Turma;
import com.example.gestaoEscolar.repository.TurmaDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
@Service
public class TurmaService {
    private final TurmaDAO repository;
    private final TurmaMapper mapper;

    public TurmaService(TurmaDAO repository, TurmaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CriacaoTurmaRespostaDTO criar(CriacaoTurmaRequisicaoDTO requisicaoTurma) throws SQLException{
        return mapper.paraRespostaDto(repository.inserirTurma(mapper.paraEntidade(requisicaoTurma)));
    }

    public List<CriacaoTurmaRespostaDTO> listarTurmas() throws SQLException{
        return repository.listarTurmas().stream().map(mapper::paraRespostaDto).toList();
    }

    public CriacaoTurmaRespostaDTO listarPorId(int id) throws SQLException{
        Turma turma = repository.buscarTurmaPorId(id);

        if(turma == null){
            throw new RuntimeException("Turma inexistente!");
        }
        return mapper.paraRespostaDto(repository.buscarTurmaPorId(id));
    }

    public CriacaoTurmaRespostaDTO atualizarTurma(int id, CriacaoTurmaRequisicaoDTO requisicaoTurma) throws SQLException{
        Turma turma = repository.buscarTurmaPorId(id);

        if(turma == null){
            throw new RuntimeException("Turma inexistente!");
        }

        Turma newTurma = mapper.paraUpdate(requisicaoTurma, turma);
        repository.atualizarTurma(newTurma);
        return mapper.paraRespostaDto(newTurma);
    }

    public void deletarTurma(int id) throws SQLException{
        Turma turma = repository.buscarTurmaPorId(id);

        if(!repository.turmaExiste(id)){
            throw new  RuntimeException("Turma inexistente!");
        }
        repository.deletarTurma(id);
    }
}
