package com.example.gestaoEscolar.service;

import com.example.gestaoEscolar.dto.curso.CriacaoCursoRequisicaoDTO;
import com.example.gestaoEscolar.dto.curso.CriacaoCursoRespostaDTO;
import com.example.gestaoEscolar.mapper.CursoMapper;
import com.example.gestaoEscolar.model.Curso;
import com.example.gestaoEscolar.repository.CursoDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class CursoService {
    private final CursoDAO repository;
    private final CursoMapper mapper;

    public CursoService(CursoDAO repository, CursoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CriacaoCursoRespostaDTO criar(CriacaoCursoRequisicaoDTO requisicaoCurso) throws SQLException {
        return mapper.paraRespostaDto(repository.inserirCurso(mapper.paraEntidade(requisicaoCurso)));
    }

    public List<CriacaoCursoRespostaDTO> listarCursos() throws SQLException{
        return repository.listarCursos().stream().map(mapper::paraRespostaDto).toList();
    }

    public CriacaoCursoRespostaDTO listarPorId(int id)throws SQLException{
        Curso curso = repository.buscarCursoPorId(id);

        if(curso == null){
            throw new RuntimeException("Curso inexistente!");
        }

        return mapper.paraRespostaDto(repository.buscarCursoPorId(id));
    }

    public CriacaoCursoRespostaDTO atualizarCurso(int id, CriacaoCursoRequisicaoDTO requisicaoCurso) throws SQLException {
        Curso curso = repository.buscarCursoPorId(id);

        if(curso == null){
            throw new RuntimeException("Curso inexistete!");
        }

        Curso newCurso = mapper.paraUpdate(requisicaoCurso, curso);
        repository.atualizarCurso(newCurso);
        return mapper.paraRespostaDto(newCurso);
    }

    public void deletarCurso(int id) throws SQLException{
        Curso curso = repository.buscarCursoPorId(id);

        if(!repository.cursoExiste(id)){
            throw new RuntimeException("Curso inexistente!");
        }
        repository.deletarCurso(id);
    }
}
