package com.example.gestaoEscolar.service;
import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRequisicaoDTO;
import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRespostaDTO;
import com.example.gestaoEscolar.mapper.AlunoMapper;
import com.example.gestaoEscolar.model.Aluno;
import com.example.gestaoEscolar.repository.AlunoDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class AlunoService {
    private final AlunoMapper mapper;
    private final AlunoDAO repository;

    public AlunoService(AlunoMapper mapper, AlunoDAO repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public CriacaoAlunoRespostaDTO criar(CriacaoAlunoRequisicaoDTO requisicaoDTO) throws SQLException{
        return mapper.paraRespostaDto(repository.inserirAluno(mapper.paraEntidade((requisicaoDTO))));
    }

    public List<CriacaoAlunoRespostaDTO> listarAlunos() throws SQLException{
        return repository.listarAlunos().stream().map(mapper::paraRespostaDto).toList();
    }

    public CriacaoAlunoRespostaDTO listarPorId(int id) throws SQLException{
        Aluno aluno = repository.buscarAlunoPorId(id);

        if(aluno == null){
            throw new RuntimeException("Aluno inexistente!");
        }
        return mapper.paraRespostaDto(repository.buscarAlunoPorId(id));
    }

    public CriacaoAlunoRespostaDTO atualizarAluno(int id, CriacaoAlunoRequisicaoDTO requisicaoAluno) throws SQLException{
        Aluno aluno = repository.buscarAlunoPorId(id);

        if(aluno == null){
            throw new RuntimeException("Aluno inexistente!");
        }

        Aluno newAluno = mapper.paraUpdate(requisicaoAluno, aluno);
        repository.atualizarAluno(newAluno);
        return mapper.paraRespostaDto(newAluno);
    }

    public void deletarAluno(int id) throws SQLException{
        Aluno aluno = repository.buscarAlunoPorId(id);
        if(!repository.alunoExiste(id)){
            throw new RuntimeException("Aluno inexistente!");
        }
        repository.deletarAluno(id);
    }
}
