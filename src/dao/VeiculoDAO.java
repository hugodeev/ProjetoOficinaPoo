package dao;

import entity.Veiculo;
import entity.Cliente;
import conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeiculoDAO {
    
    private ClienteDAO clienteDAO = new ClienteDAO();
    
    // CREATE
    public void inserir(Veiculo veiculo) {
        String sql = "INSERT INTO veiculo (placa, marca, modelo, ano, cliente_id) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, veiculo.getPlaca());
            ps.setString(2, veiculo.getMarca());
            ps.setString(3, veiculo.getModelo());
            ps.setInt(4, veiculo.getAno());
            ps.setInt(5, veiculo.getCliente().getClienteId());
            
            ps.executeUpdate();
            
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                veiculo.setVeiculoId(rs.getInt(1));
            }
            
            System.out.println("✅ Veículo inserido com sucesso! ID: " + veiculo.getVeiculoId());
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir veículo: " + e.getMessage());
        }
    }
    
    // READ - todos
    public List<Veiculo> listarTodos() {
        List<Veiculo> veiculos = new ArrayList<>();
        String sql = "SELECT v.*, c.nome as cliente_nome FROM veiculo v " +
                     "JOIN cliente c ON v.cliente_id = c.cliente_id " +
                     "ORDER BY v.placa";
        
        try (Statement stmt = Conexao.getConexao().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Veiculo v = new Veiculo();
                v.setVeiculoId(rs.getInt("veiculo_id"));
                v.setPlaca(rs.getString("placa"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                v.setAno(rs.getInt("ano"));
                
                // Buscar cliente completo
                Cliente c = clienteDAO.buscarPorId(rs.getInt("cliente_id"));
                v.setCliente(c);
                
                veiculos.add(v);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar veículos: " + e.getMessage());
        }
        
        return veiculos;
    }
    
    // READ - por ID
    public Veiculo buscarPorId(int id) {
        String sql = "SELECT * FROM veiculo WHERE veiculo_id = ?";
        Veiculo veiculo = null;
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                veiculo = new Veiculo();
                veiculo.setVeiculoId(rs.getInt("veiculo_id"));
                veiculo.setPlaca(rs.getString("placa"));
                veiculo.setMarca(rs.getString("marca"));
                veiculo.setModelo(rs.getString("modelo"));
                veiculo.setAno(rs.getInt("ano"));
                
                Cliente c = clienteDAO.buscarPorId(rs.getInt("cliente_id"));
                veiculo.setCliente(c);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar veículo: " + e.getMessage());
        }
        
        return veiculo;
    }
    
    // READ - por Cliente
    public List<Veiculo> buscarPorCliente(int clienteId) {
        List<Veiculo> veiculos = new ArrayList<>();
        String sql = "SELECT * FROM veiculo WHERE cliente_id = ?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Veiculo v = new Veiculo();
                v.setVeiculoId(rs.getInt("veiculo_id"));
                v.setPlaca(rs.getString("placa"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                v.setAno(rs.getInt("ano"));
                
                veiculos.add(v);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar veículos do cliente: " + e.getMessage());
        }
        
        return veiculos;
    }
    
    // UPDATE
    public void atualizar(Veiculo veiculo) {
        String sql = "UPDATE veiculo SET placa=?, marca=?, modelo=?, ano=? WHERE veiculo_id=?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setString(1, veiculo.getPlaca());
            ps.setString(2, veiculo.getMarca());
            ps.setString(3, veiculo.getModelo());
            ps.setInt(4, veiculo.getAno());
            ps.setInt(5, veiculo.getVeiculoId());
            
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("✅ Veículo atualizado com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar veículo: " + e.getMessage());
        }
    }
    
    // DELETE
    public void deletar(int id) {
        String sql = "DELETE FROM veiculo WHERE veiculo_id = ?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            
            if (linhas > 0) {
                System.out.println("✅ Veículo deletado com sucesso!");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao deletar veículo: " + e.getMessage());
        }
    }
}