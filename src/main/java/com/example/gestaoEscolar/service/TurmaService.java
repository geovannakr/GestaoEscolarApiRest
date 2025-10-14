package com.example.gestaoEscolar.service;

import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRequisicaoDTO;
import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRespostaDTO;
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

    public CriacaoProfessorRespostaDTO criar(CriacaoProfessorRequisicaoDTO requisicaoProfessor) throws SQLException {
        return mapper.paraRespostaDto(repository.inserirTurma(mapper.paraEntidade(requisicaoTurma)));
    }
}
