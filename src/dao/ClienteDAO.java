package dao;

import entity.Cliente;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    
    // CREATE
    public void inserir(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, cpf, telefone, estado, cidade, rua, data_cadastro) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getCpf());
            ps.setString(3, cliente.getTelefone());
            ps.setString(4, cliente.getEstado());
            ps.setString(5, cliente.getCidade());
            ps.setString(6, cliente.getRua());
            ps.setDate(7, Date.valueOf(cliente.getDataCadastro()));
            
            ps.executeUpdate();
            
            // Recuperar ID gerado
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                cliente.setClienteId(rs.getInt(1));
            }
            
            System.out.println("✅ Cliente inserido com sucesso! ID: " + cliente.getClienteId());
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir cliente: " + e.getMessage());
        }
    }
    
    // READ - todos
    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente ORDER BY nome";
        
        try (Statement stmt = Conexao.getConexao().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setClienteId(rs.getInt("cliente_id"));
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setEstado(rs.getString("estado"));
                c.setCidade(rs.getString("cidade"));
                c.setRua(rs.getString("rua"));
                c.setDataCadastro(rs.getDate("data_cadastro").toLocalDate());
                
                clientes.add(c);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar clientes: " + e.getMessage());
        }
        
        return clientes;
    }
    
    // READ - por ID
    public Cliente buscarPorId(int id) {
        String sql = "SELECT * FROM cliente WHERE cliente_id = ?";
        Cliente cliente = null;
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setClienteId(rs.getInt("cliente_id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCpf(rs.getString("cpf"));
                cliente.setTelefone(rs.getString("telefone"));
                cliente.setEstado(rs.getString("estado"));
                cliente.setCidade(rs.getString("cidade"));
                cliente.setRua(rs.getString("rua"));
                cliente.setDataCadastro(rs.getDate("data_cadastro").toLocalDate());
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar cliente: " + e.getMessage());
        }
        
        return cliente;
    }
    
    // UPDATE
    public void atualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nome=?, telefone=?, estado=?, cidade=?, rua=? WHERE cliente_id=?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setString(1, cliente.getNome());
            ps.setString(2, cliente.getTelefone());
            ps.setString(3, cliente.getEstado());
            ps.setString(4, cliente.getCidade());
            ps.setString(5, cliente.getRua());
            ps.setInt(6, cliente.getClienteId());
            
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("✅ Cliente atualizado com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar cliente: " + e.getMessage());
        }
    }
    
    // DELETE
    public void deletar(int id) {
        String sql = "DELETE FROM cliente WHERE cliente_id = ?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            
            if (linhas > 0) {
                System.out.println("✅ Cliente deletado com sucesso!");
            } else {
                System.out.println("⚠️ Cliente não encontrado.");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao deletar cliente: " + e.getMessage());
        }
    }
}