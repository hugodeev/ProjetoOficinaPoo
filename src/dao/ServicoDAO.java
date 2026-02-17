package dao;

import entity.Servico;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicoDAO {
    
    // CREATE
    public void inserir(Servico servico) {
        String sql = "INSERT INTO servico (nome, descricao, preco, tempo_estimado) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, servico.getNome());
            ps.setString(2, servico.getDescricao());
            ps.setDouble(3, servico.getPreco());
            ps.setString(4, servico.getTempoEstimado());
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                servico.setServicoId(rs.getInt(1));
            }
            
            System.out.println("✅ Serviço inserido com sucesso! ID: " + servico.getServicoId());
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir serviço: " + e.getMessage());
        }
    }
    
    // READ - todos
    public List<Servico> listarTodos() {
        List<Servico> servicos = new ArrayList<>();
        String sql = "SELECT * FROM servico ORDER BY nome";
        
        try (Statement stmt = Conexao.getConexao().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Servico s = new Servico();
                s.setServicoId(rs.getInt("servico_id"));
                s.setNome(rs.getString("nome"));
                s.setDescricao(rs.getString("descricao"));
                s.setPreco(rs.getDouble("preco"));
                s.setTempoEstimado(rs.getString("tempo_estimado"));
                
                servicos.add(s);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar serviços: " + e.getMessage());
        }
        
        return servicos;
    }
    
    // READ - por ID
    public Servico buscarPorId(int id) {
        String sql = "SELECT * FROM servico WHERE servico_id = ?";
        Servico servico = null;
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                servico = new Servico();
                servico.setServicoId(rs.getInt("servico_id"));
                servico.setNome(rs.getString("nome"));
                servico.setDescricao(rs.getString("descricao"));
                servico.setPreco(rs.getDouble("preco"));
                servico.setTempoEstimado(rs.getString("tempo_estimado"));
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar serviço: " + e.getMessage());
        }
        
        return servico;
    }
    
    // UPDATE
    public void atualizar(Servico servico) {
        String sql = "UPDATE servico SET nome=?, descricao=?, preco=?, tempo_estimado=? WHERE servico_id=?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setString(1, servico.getNome());
            ps.setString(2, servico.getDescricao());
            ps.setDouble(3, servico.getPreco());
            ps.setString(4, servico.getTempoEstimado());
            ps.setInt(5, servico.getServicoId());
            
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("✅ Serviço atualizado com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar serviço: " + e.getMessage());
        }
    }
    
    // DELETE
    public void deletar(int id) {
        String sql = "DELETE FROM servico WHERE servico_id = ?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            
            if (linhas > 0) {
                System.out.println("✅ Serviço deletado com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao deletar serviço: " + e.getMessage());
        }
    }
}