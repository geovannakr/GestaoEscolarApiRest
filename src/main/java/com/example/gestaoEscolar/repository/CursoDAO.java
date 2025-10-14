package com.example.gestaoEscolar.repository;

import com.example.gestaoEscolar.conexao.Conexao;
import com.example.gestaoEscolar.model.Curso;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@Repository
public class CursoDAO {

    public Curso inserirCurso(Curso curso) throws SQLException{
        String query = "INSERT INTO curso(nome, codigo) VALUES (?,?)";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, curso.getNome());
            stmt.setString(2, curso.getCodigo());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                curso.setId(rs.getInt(1));
            }
        }
        return curso;
    }

    public List<Curso> listarCursos() throws SQLException{
        String query = "SELECT id, nome, codigo FROM curso";
        List<Curso> cursos = new ArrayList<>();

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String codigo = rs.getString("codigo");

                var curso = new Curso(id, nome, codigo);
                cursos.add(curso);
            }
        }
        return cursos;
    }

    public List<String> listarNomeProfessores(int id) throws SQLException {
        List<String> professores = new ArrayList<>();
        String query = "SELECT p.nome as professor " +
                "FROM professor p " +
                "LEFT JOIN turma t " +
                "ON p.id = t.professor_id " +
                "LEFT JOIN curso c " +
                "ON t.curso_id = c.id " +
                "WHERE c.id = ?";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                professores.add(rs.getString("professor"));
            }
        }

        return professores;
    }

    public List<String> listaProfessorNome(List<Integer> idsProfessores) throws SQLException {
        String query = """
                SELECT nome
                FROM professor
                WHERE id IN """+ GerarIn.gerando(idsProfessores.size());

        List<String> nomeProfessores = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            for(int i = 0; i < idsProfessores.size(); i++){
                stmt.setInt(i + 1, idsProfessores.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                String nome = rs.getString("nome");
                nomeProfessores.add(nome);
            }
        }
        return nomeProfessores;
    }

    public Curso buscarCursoPorId(int id) throws SQLException{
        String query = "SELECT id, nome, codigo FROM curso WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int idNew = rs.getInt("id");
                String nome = rs.getString("nome");
                String codigo = rs.getString("codigo");

                return new Curso(idNew, nome, codigo);
            }
        }
        return null;
    }

    public void atualizarCurso(int id, Curso curso) throws SQLException{
        String query = "UPDATE curso SET nome = ?, codigo = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setString(1, curso.getNome());
            stmt.setString(2, curso.getCodigo());
            stmt.setInt(3, id);
            stmt.executeUpdate();
        }
    }

    public void deletarCurso(int id) throws SQLException{
        String query = "DELETE FROM curso WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,id);
            stmt.executeUpdate();
        }
    }
}
