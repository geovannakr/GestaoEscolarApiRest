package com.example.gestaoEscolar.repository;

import com.example.gestaoEscolar.Conexao.Conexao;
import com.example.gestaoEscolar.model.Professor;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class ProfessorDAO {

    public boolean buscarProfessorDuplicado(String email) throws SQLException{
        String query = "SELECT nome FROM professor WHERE email = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1,email);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }
        return false;
    }

    public Professor inserirProfessor(Professor professor) throws SQLException{
        String query = "INSERT INTO professor(nome, email, disciplina) VALUES (?,?,?)";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query,Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getDisciplina());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                professor.setId(rs.getInt(1));
            }
        }
        return professor;
    }

    public List<Professor> listarProfessores() throws SQLException{
        String query = "SELECT id, nome, email, disciplina FROM professor";
        List<Professor> professores = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String disciplina = rs.getString("disciplina");

                var professor = new Professor(id, nome, email, disciplina);
                professores.add(professor);
            }
        }
        return professores;
    }

    public Professor buscarProfessorPorId(int id) throws SQLException{
        String query = "SELECT id, nome, email, disciplina FROM professor WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int idNew = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String disciplina = rs.getString("disciplina");

                return new Professor(idNew, nome, email, disciplina);
            }
        }
        return null;
    }

    public void atualizarProfessor(Professor professor) throws SQLException{
        String query = "UPDATE professor SET nome = ?, email = ?, disciplina = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getDisciplina());
            stmt.setInt(4,professor.getId());
            stmt.executeUpdate();
        }
    }

    public boolean professorExiste(int id) throws SQLException{
        String query = "SELECT id FROM professor WHERE id = ?";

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

    public void deletarProfessor(int id) throws SQLException{
        String query = "DELETE FROM professor WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            stmt.executeUpdate();
        }
    }
}
