package com.example.gestaoEscolar.repository;

import com.example.gestaoEscolar.Conexao.Conexao;
import com.example.gestaoEscolar.model.Curso;
import com.example.gestaoEscolar.model.Turma;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TurmaDAO {

    public boolean buscarTurmaDuplicada(String nome, int idCurso) throws SQLException{
        String query = "SELECT id FROM turma WHERE nome = ? AND curso_id = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1,nome);
            stmt.setInt(1,idCurso);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }
        return false;
    }

    public Turma inserirTurma(Turma turma) throws SQLException{
        String query = "INSERT INTO turma(nome, curso_id, professor_id) VALUES (?,?,?)";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, turma.getNome());
            stmt.setInt(2,turma.getIdCurso());
            stmt.setInt(3,turma.getIdProfessor());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                turma.setId(rs.getInt(1));
            }
        }
        return turma;
    }

    public List<Turma> listarTurmas() throws SQLException{
        String query = "SELECT id, nome, curso_id, professor_id FROM turma";
        List<Turma> turmas = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                int idCurso = rs.getInt("curso_id");
                int idProfessor = rs.getInt("professor_id");

                var turma = new Turma(id, nome, idCurso, idProfessor);
                turmas.add(turma);
            }
        }
        return turmas;
    }

    public Turma buscarTurmaPorId(int id) throws SQLException{
        String query = "SELECT id, nome, curso_id, professor_id FROM turma WHERE id = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int idNew = rs.getInt("id");
                String nome = rs.getString("nome");
                int idCurso = rs.getInt("curso_id");
                int idProfessor = rs.getInt("professor_id");

                return new Turma(idNew, nome, idCurso, idProfessor);
            }
        }
        return null;
    }

    public void atualizarTurma(Turma turma) throws SQLException{
        String query = "UPDATE turma SET nome = ?, curso_id = ?, professor_id = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

           stmt.setString(1,turma.getNome());
           stmt.setInt(2,turma.getIdCurso());
           stmt.setInt(3,turma.getIdProfessor());
           stmt.setInt(4,turma.getId());
           stmt.executeUpdate();
        }
    }

    public boolean turmaExiste(int id) throws SQLException{
        String query = "SELECT id FROM turma WHERE id = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }
        return false;
    }

    public void deletarTurma(int id) throws SQLException{
        String query = "DELETE FROM turma WHERE id = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            stmt.executeUpdate();
        }
    }


}
