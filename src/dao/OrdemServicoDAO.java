package dao;

import entity.*;
import conexao.Conexao;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemServicoDAO {
    
    private VeiculoDAO veiculoDAO = new VeiculoDAO();
    private MecanicoDAO mecanicoDAO = new MecanicoDAO();
    private PecaDAO pecaDAO = new PecaDAO();
    private ServicoDAO servicoDAO = new ServicoDAO();
    
    // CREATE - Ordem completa com itens
    public void inserir(OrdemServico ordem) {
        String sql = "INSERT INTO ordem_servico (data_abertura, status, valor_total, veiculo_id, mecanico_id) " +
                     "VALUES (?, ?, ?, ?, ?)";
        
        Connection conn = Conexao.getConexao();
        
        try {
            conn.setAutoCommit(false); // Inicia transação
            
            // Inserir ordem
            try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                
                ps.setDate(1, Date.valueOf(ordem.getDataAbertura()));
                ps.setString(2, ordem.getStatus());
                ps.setDouble(3, ordem.getValorTotal());
                ps.setInt(4, ordem.getVeiculo().getVeiculoId());
                ps.setInt(5, ordem.getMecanico().getMecanicoId());
                
                ps.executeUpdate();
                
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    ordem.setOrdemId(rs.getInt(1));
                }
            }
            
            // Inserir peças
            for (OrdemPeca op : ordem.getPecas()) {
                String sqlPeca = "INSERT INTO ordem_peca (ordem_id, peca_id, quantidade) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sqlPeca)) {
                    ps.setInt(1, ordem.getOrdemId());
                    ps.setInt(2, op.getPeca().getPecaId());
                    ps.setInt(3, op.getQuantidade());
                    ps.executeUpdate();
                }
            }
            
            // Inserir serviços
            for (OrdemServicoItem osi : ordem.getServicos()) {
                String sqlServico = "INSERT INTO ordem_servico_item (ordem_id, servico_id) VALUES (?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(sqlServico)) {
                    ps.setInt(1, ordem.getOrdemId());
                    ps.setInt(2, osi.getServico().getServicoId());
                    ps.executeUpdate();
                }
            }
            
            conn.commit(); // Confirma transação
            System.out.println("✅ Ordem de serviço inserida com sucesso! ID: " + ordem.getOrdemId());
            
        } catch (SQLException e) {
            try {
                conn.rollback(); // Desfaz em caso de erro
                System.err.println("❌ Transação desfeita. Erro: " + e.getMessage());
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // READ - todos
    public List<OrdemServico> listarTodos() {
        List<OrdemServico> ordens = new ArrayList<>();
        String sql = "SELECT * FROM ordem_servico ORDER BY data_abertura DESC";
        
        try (Statement stmt = Conexao.getConexao().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                OrdemServico os = new OrdemServico();
                os.setOrdemId(rs.getInt("ordem_id"));
                os.setDataAbertura(rs.getDate("data_abertura").toLocalDate());
                os.setStatus(rs.getString("status"));
                os.setValorTotal(rs.getDouble("valor_total"));
                
                Veiculo v = veiculoDAO.buscarPorId(rs.getInt("veiculo_id"));
                Mecanico m = mecanicoDAO.buscarPorId(rs.getInt("mecanico_id"));
                
                os.setVeiculo(v);
                os.setMecanico(m);
                
                // Carregar itens da ordem
                carregarItensOrdem(os);
                
                ordens.add(os);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar ordens: " + e.getMessage());
        }
        
        return ordens;
    }
    
    // READ - por ID
    public OrdemServico buscarPorId(int id) {
        String sql = "SELECT * FROM ordem_servico WHERE ordem_id = ?";
        OrdemServico os = null;
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                os = new OrdemServico();
                os.setOrdemId(rs.getInt("ordem_id"));
                os.setDataAbertura(rs.getDate("data_abertura").toLocalDate());
                os.setStatus(rs.getString("status"));
                os.setValorTotal(rs.getDouble("valor_total"));
                
                Veiculo v = veiculoDAO.buscarPorId(rs.getInt("veiculo_id"));
                Mecanico m = mecanicoDAO.buscarPorId(rs.getInt("mecanico_id"));
                
                os.setVeiculo(v);
                os.setMecanico(m);
                
                // Carregar itens da ordem
                carregarItensOrdem(os);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar ordem: " + e.getMessage());
        }
        
        return os;
    }
    
    // Método auxiliar para carregar itens da ordem
    private void carregarItensOrdem(OrdemServico os) {
        // Carregar peças
        String sqlPecas = "SELECT * FROM ordem_peca WHERE ordem_id = ?";
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sqlPecas)) {
            ps.setInt(1, os.getOrdemId());
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Peca peca = pecaDAO.buscarPorId(rs.getInt("peca_id"));
                OrdemPeca op = new OrdemPeca(os, peca, rs.getInt("quantidade"));
                os.getPecas().add(op);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Carregar serviços
        String sqlServicos = "SELECT * FROM ordem_servico_item WHERE ordem_id = ?";
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sqlServicos)) {
            ps.setInt(1, os.getOrdemId());
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Servico servico = servicoDAO.buscarPorId(rs.getInt("servico_id"));
                OrdemServicoItem osi = new OrdemServicoItem(os, servico);
                os.getServicos().add(osi);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // UPDATE status
    public void atualizarStatus(int ordemId, String novoStatus) {
        String sql = "UPDATE ordem_servico SET status = ? WHERE ordem_id = ?";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setString(1, novoStatus);
            ps.setInt(2, ordemId);
            
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("✅ Status da ordem atualizado para: " + novoStatus);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar status: " + e.getMessage());
        }
    }
    
    // DELETE
    public void deletar(int id) {
        Connection conn = Conexao.getConexao();
        
        try {
            conn.setAutoCommit(false);
            
            // Deletar itens (peças e serviços)
            String deletePecas = "DELETE FROM ordem_peca WHERE ordem_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deletePecas)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
            
            String deleteServicos = "DELETE FROM ordem_servico_item WHERE ordem_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteServicos)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
            
            // Deletar ordem
            String deleteOrdem = "DELETE FROM ordem_servico WHERE ordem_id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteOrdem)) {
                ps.setInt(1, id);
                int linhas = ps.executeUpdate();
                
                if (linhas > 0) {
                    System.out.println("✅ Ordem deletada com sucesso!");
                }
            }
            
            conn.commit();
            
        } catch (SQLException e) {
            try {
                conn.rollback();
                System.err.println("❌ Erro ao deletar ordem: " + e.getMessage());
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Relatórios
    public List<OrdemServico> buscarPorPeriodo(LocalDate inicio, LocalDate fim) {
        List<OrdemServico> ordens = new ArrayList<>();
        String sql = "SELECT * FROM ordem_servico WHERE data_abertura BETWEEN ? AND ? ORDER BY data_abertura";
        
        try (PreparedStatement ps = Conexao.getConexao().prepareStatement(sql)) {
            
            ps.setDate(1, Date.valueOf(inicio));
            ps.setDate(2, Date.valueOf(fim));
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                OrdemServico os = new OrdemServico();
                os.setOrdemId(rs.getInt("ordem_id"));
                os.setDataAbertura(rs.getDate("data_abertura").toLocalDate());
                os.setStatus(rs.getString("status"));
                os.setValorTotal(rs.getDouble("valor_total"));
                
                ordens.add(os);
            }
            
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar ordens por período: " + e.getMessage());
        }
        
        return ordens;
    }
}