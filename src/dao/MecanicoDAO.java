package dao;

import entity.Mecanico;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MecanicoDAO {
    
    // CREATE
    public void inserir(Mecanico mecanico) {
        String sql = "INSERT INTO mecanico (nome, cpf, telefone, especialidade) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, mecanico.getNome());
            ps.setString(2, mecanico.getCpf());
            ps.setString(3, mecanico.getTelefone());
            ps.setString(4, mecanico.getEspecialidade());
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                mecanico.setMecanicoId(rs.getInt(1));
            }
            
            System.out.println("✅ Mecânico inserido com sucesso! ID: " + mecanico.getMecanicoId());
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir mecânico: " + e.getMessage());
        }
    }
    
    // READ - todos
    public List<Mecanico> listarTodos() {
        List<Mecanico> mecanicos = new ArrayList<>();
        String sql = "SELECT * FROM mecanico ORDER BY nome";
        
        try (Statement stmt = Conexao.getConexao().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Mecanico m = new Mecanico();
                m.setMecanicoId(rs.getInt("mecanico_id"));
                m.setNome(rs.getString("nome"));
                m.setCpf(rs.getString("cpf"));
                m.setTelefone(rs.getString("telefone"));
                m.setEspecialidade(rs.getString("especialidade"));
                
                mecanicos.add(m);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar mecânicos: " + e.getMessage());
        }
        
        return mecanicos;
    }
    
    // READ - por ID
    public Mecanico buscarPorId(int id) {
        String sql = "SELECT * FROM mecanico WHERE mecanico_id = ?";
        Mecanico mecanico = null;
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                mecanico = new Mecanico();
                mecanico.setMecanicoId(rs.getInt("mecanico_id"));
                mecanico.setNome(rs.getString("nome"));
                mecanico.setCpf(rs.getString("cpf"));
                mecanico.setTelefone(rs.getString("telefone"));
                mecanico.setEspecialidade(rs.getString("especialidade"));
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar mecânico: " + e.getMessage());
        }
        
        return mecanico;
    }
    
    // UPDATE
    public void atualizar(Mecanico mecanico) {
        String sql = "UPDATE mecanico SET nome=?, telefone=?, especialidade=? WHERE mecanico_id=?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setString(1, mecanico.getNome());
            ps.setString(2, mecanico.getTelefone());
            ps.setString(3, mecanico.getEspecialidade());
            ps.setInt(4, mecanico.getMecanicoId());
            
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("✅ Mecânico atualizado com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar mecânico: " + e.getMessage());
        }
    }
    
    // DELETE
    public void deletar(int id) {
        String sql = "DELETE FROM mecanico WHERE mecanico_id = ?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            
            if (linhas > 0) {
                System.out.println("✅ Mecânico deletado com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao deletar mecânico: " + e.getMessage());
        }
    }
}