package dao;

import entity.Peca;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PecaDAO {
    
    // CREATE
    public void inserir(Peca peca) {
        String sql = "INSERT INTO peca (nome, descricao, preco, quantidade_estoque) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, peca.getNome());
            ps.setString(2, peca.getDescricao());
            ps.setDouble(3, peca.getPreco());
            ps.setInt(4, peca.getQuantidadeEstoque());
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                peca.setPecaId(rs.getInt(1));
            }
            
            System.out.println("✅ Peça inserida com sucesso! ID: " + peca.getPecaId());
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir peça: " + e.getMessage());
        }
    }
    
    // READ - todos
    public List<Peca> listarTodos() {
        List<Peca> pecas = new ArrayList<>();
        String sql = "SELECT * FROM peca ORDER BY nome";
        
        try (Statement stmt = Conexao.getConexao().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Peca p = new Peca();
                p.setPecaId(rs.getInt("peca_id"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                p.setPreco(rs.getDouble("preco"));
                p.setQuantidadeEstoque(rs.getInt("quantidade_estoque"));
                
                pecas.add(p);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar peças: " + e.getMessage());
        }
        
        return pecas;
    }
    
    // READ - por ID
    public Peca buscarPorId(int id) {
        String sql = "SELECT * FROM peca WHERE peca_id = ?";
        Peca peca = null;
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                peca = new Peca();
                peca.setPecaId(rs.getInt("peca_id"));
                peca.setNome(rs.getString("nome"));
                peca.setDescricao(rs.getString("descricao"));
                peca.setPreco(rs.getDouble("preco"));
                peca.setQuantidadeEstoque(rs.getInt("quantidade_estoque"));
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar peça: " + e.getMessage());
        }
        
        return peca;
    }
    
    // UPDATE
    public void atualizar(Peca peca) {
        String sql = "UPDATE peca SET nome=?, descricao=?, preco=?, quantidade_estoque=? WHERE peca_id=?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setString(1, peca.getNome());
            ps.setString(2, peca.getDescricao());
            ps.setDouble(3, peca.getPreco());
            ps.setInt(4, peca.getQuantidadeEstoque());
            ps.setInt(5, peca.getPecaId());
            
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("✅ Peça atualizada com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar peça: " + e.getMessage());
        }
    }
    
    // DELETE
    public void deletar(int id) {
        String sql = "DELETE FROM peca WHERE peca_id = ?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            
            if (linhas > 0) {
                System.out.println("✅ Peça deletada com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao deletar peça: " + e.getMessage());
        }
    }
}