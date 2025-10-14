package com.example.gestaoEscolar.service;

import com.example.gestaoEscolar.dto.curso.CriacaoCursoRequisicaoDTO;
import com.example.gestaoEscolar.dto.curso.CriacaoCursoRespostaDTO;
import com.example.gestaoEscolar.mapper.CursoMapper;
import com.example.gestaoEscolar.model.Curso;
import com.example.gestaoEscolar.repository.CursoDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CursoService {

    private CursoDAO repository;
    private CursoMapper mapper;

    public CursoService(CursoDAO repository, CursoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<CriacaoCursoRespostaDTO> listarCursos() throws SQLException {
        List<CriacaoCursoRespostaDTO> cursos = new ArrayList<>();

        for(Curso curso : repository.listarCursos()){
            cursos.add(
                    mapper.paraRespostaDto
                            (curso, repository.listarNomeProfessores(curso.getId())));
        }

        return cursos;
    }

    public CriacaoCursoRespostaDTO buscarCursoPorId(int id) throws SQLException{
        Curso curso = repository.buscarCursoPorId(id);

        if(curso == null){
            throw new RuntimeException("Curso não existe!");
        }

        return mapper.paraRespostaDto(curso, repository.listarNomeProfessores(curso.getId()));
    }

    public CriacaoCursoRespostaDTO criar(CriacaoCursoRequisicaoDTO requisicaoDTO) throws SQLException{
        List<String> nomeProfessores = repository.listaProfessorNome(requisicaoDTO.listaProfessorIds());

        return mapper.paraRespostaDto(repository.inserirCurso(mapper.paraEntidade(requisicaoDTO)), nomeProfessores);
    }

    public CriacaoCursoRespostaDTO atualizar(int id, CriacaoCursoRequisicaoDTO requisicaoDTO) throws SQLException{
        Curso curso = repository.buscarCursoPorId(id);

        if(curso == null){
            throw new RuntimeException("Professor não existe!");
        }

        List<String> professores = repository.listaProfessorNome(requisicaoDTO.listaProfessorIds());

        Curso newCurso = mapper.paraUpdate(requisicaoDTO, curso);
        repository.atualizarCurso(id, newCurso);
        return mapper.paraRespostaDto(newCurso, professores);
    }

    public void excluir(int id) throws SQLException{
        Curso curso = repository.buscarCursoPorId(id);

        if(curso == null){
            throw new RuntimeException("Curso não existe!");
        }

        repository.deletarCurso(id);
    }

}