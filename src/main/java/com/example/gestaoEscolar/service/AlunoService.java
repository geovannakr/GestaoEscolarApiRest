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

    private AlunoDAO repository;
    private AlunoMapper mapper;

    public AlunoService(AlunoDAO repository, AlunoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<CriacaoAlunoRespostaDTO> listarAlunos() throws SQLException {
        return repository.listarAlunos()
                .stream()
                .map(mapper::paraRespostaDto)
                .toList();
    }

    public CriacaoAlunoRespostaDTO buscarAlunoPorId(int id) throws SQLException{
        Aluno aluno = repository.buscarAlunoPorId(id);

        if(aluno == null){
            throw new RuntimeException("Aluno não existe!");
        }

        return mapper.paraRespostaDto(aluno);
    }

    public CriacaoAlunoRespostaDTO criar(CriacaoAlunoRequisicaoDTO requisicaoDTO) throws SQLException{
        return mapper.paraRespostaDto(repository.criarAluno(mapper.paraEntidade(requisicaoDTO)));
    }

    public CriacaoAlunoRespostaDTO atualizar(int id, CriacaoAlunoRequisicaoDTO requisicaoDto) throws SQLException{
        Aluno aluno = repository.buscarAlunoPorId(id);

        if(aluno == null){
            throw new RuntimeException("Aluno não existe!");
        }

        Aluno newAluno = mapper.paraUpdate(requisicaoDto, aluno);
        repository.atualizarAluno(id, newAluno);
        return mapper.paraRespostaDto(newAluno);
    }

    public void excluir(int id) throws SQLException{
        Aluno aluno = repository.buscarAlunoPorId(id);

        if(aluno == null){
            throw new RuntimeException("Aluno não existe!");
        }

        repository.excluirAluno(id);
    }
}