package com.example.gestaoEscolar.service;

import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRequisicaoDTO;
import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRespostaDTO;
import com.example.gestaoEscolar.mapper.ProfessorMapper;
import com.example.gestaoEscolar.model.Professor;
import com.example.gestaoEscolar.repository.ProfessorDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ProfessorService {
    private final ProfessorDAO repository;
    private final ProfessorMapper mapper;

    public ProfessorService(ProfessorDAO repository, ProfessorMapper mapper){ this.repository = repository; this.mapper = mapper; }

    public CriacaoProfessorRespostaDTO criar(CriacaoProfessorRequisicaoDTO requisicaoProfessor) throws SQLException {
        return mapper.paraRespostaDto(repository.inserirProfessor(mapper.paraEntidade(requisicaoProfessor)));
    }

    public List<CriacaoProfessorRespostaDTO> listarProfessores() throws SQLException{
        return repository.listarProfessores().stream().map(mapper::paraRespostaDto).toList();
    }

    public CriacaoProfessorRespostaDTO listarPorId(int id) throws SQLException{
        Professor professor = repository.buscarProfessorPorId(id);

        if(professor == null){
            throw new RuntimeException("Professor inexistente!");
        }
        return mapper.paraRespostaDto(repository.buscarProfessorPorId(id));
    }

    public CriacaoProfessorRespostaDTO atualizarProfessor(int id, CriacaoProfessorRequisicaoDTO requisicaoProfessor) throws SQLException{
        Professor professor = repository.buscarProfessorPorId(id);

        if(professor == null){
            throw new RuntimeException("Professor inexistente!");
        }

        Professor newProfessor = mapper.paraUpdate(requisicaoProfessor, professor);
        repository.atualizarProfessor(newProfessor);
        return mapper.paraRespostaDto(newProfessor);
    }

    public void deletarProfessor(int id) throws SQLException{
        Professor professor = repository.buscarProfessorPorId(id);

        if(!repository.professorExiste(id)){
            throw new RuntimeException("Professor inexistente!");
        }
        repository.deletarProfessor(id);
    }
}
