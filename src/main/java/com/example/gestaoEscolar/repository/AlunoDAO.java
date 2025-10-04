package com.example.gestaoEscolar.repository;

import com.example.gestaoEscolar.Conexao.Conexao;
import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRequisicaoDTO;
import com.example.gestaoEscolar.model.Aluno;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AlunoDAO {

    public boolean buscarAlunoDuplicado(Aluno aluno) throws SQLException{
        String query = "SELECT nome FROM aluno WHERE email = ? OR matricula = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1, aluno.getEmail());
            stmt.setString(2, aluno.getMatricula());
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return true;
            }
        }
        return false;
    }

    public Aluno inserirAluno(Aluno aluno) throws SQLException {
        String query = "INSERT INTO aluno(nome, email, matricula, data_nascimento) VALUES (?,?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getMatricula());
            stmt.setDate(4,Date.valueOf(aluno.getDataNascimento()));
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                aluno.setId(rs.getInt(1));
            }
        }
        return aluno;
    }

    public List<Aluno> listarAlunos() throws SQLException{
        String query = "SELECT id, nome, email, matricula, data_nascimento FROM aluno";
        List<Aluno> alunos = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String matricula = rs.getString("matricula");
                Date dataNascimento = rs.getDate("data_nascimento");

                var aluno = new Aluno(id, nome, email, matricula, dataNascimento.toLocalDate());
                alunos.add(aluno);
            }
        }
        return alunos;
    }

    public Aluno buscarAlunoPorId(int id) throws SQLException{
        String query = "SELECT id, nome, email, matricula, data_nascimento FROM aluno WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                int idNew = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String matricula = rs.getString("matricula");
                Date dataNascimento = rs.getDate("data_nascimento");

                return new Aluno(idNew, nome, email, matricula, dataNascimento.toLocalDate());
            }
        }
        return null;
    }

    public void atualizarAluno(Aluno aluno) throws SQLException{
        String query = "UPDATE aluno SET nome = ?, email = ?, matricula = ?, data_nascimento = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getMatricula());
            stmt.setDate(4,Date.valueOf(aluno.getDataNascimento()));
            stmt.setInt(5,aluno.getId());
            stmt.executeUpdate();
        }
    }

    public boolean alunoExiste(int id) throws SQLException{
        String query = "SELECT id FROM aluno WHERE id = ?";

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

    public void deletarAluno(int id) throws SQLException{
        String query = "DELETE FROM aluno WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            stmt.executeUpdate();
        }
    }
}
