package com.example.gestaoEscolar.repository;

import com.example.gestaoEscolar.Conexao.Conexao;
import com.example.gestaoEscolar.model.TurmaAluno;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TurmaAlunoDAO {

    public boolean buscarAlunoDuplicadoNaTurma(TurmaAluno turmaA) throws SQLException{
        String query = "SELECT aluno_id FROM  turma_aluno WHERE aluno_id = ? AND turma_id = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,turmaA.getIdAluno());
            stmt.setInt(2,turmaA.getIdTurma());
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }
        return false;
    }

    public TurmaAluno inserirTurmaAluno(TurmaAluno turmaAluno) throws SQLException{
        String query = "INSERT INTO turma_aluno(turma_id, aluno_id) VALUES (?,?)";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,turmaAluno.getIdTurma());
            stmt.setInt(2,turmaAluno.getIdAluno());
            stmt.executeUpdate();
        }
        return turmaAluno;
    }

    public List<TurmaAluno> listarTurmasAlunos() throws SQLException {
        String query = "SELECT turma_id, aluno_id FROM turma_aluno";
        List<TurmaAluno> turmasAlunos = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int idTurma = rs.getInt("turma_id");
                int idAluno = rs.getInt("aluno_id");

                var turmaA = new TurmaAluno(idTurma, idAluno);
                turmasAlunos.add(turmaA);
            }
        }
        return turmasAlunos;
    }
}
