package data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    // Configurações do banco
    private static final String URL = "jdbc:mysql://localhost:3306/oficina_db";
    private static final String USUARIO = "root";
    private static final String SENHA = "";
    
    // Método para conexão
    public static Connection getConexao() {
        try {
            // Carrega o driver do MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Cria a conexão
            Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("Conectado ao banco de dados!");
            return conexao;
            
        } catch (ClassNotFoundException e) {
            System.out.println("Driver do MySQL não encontrado!");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar com o banco: " + e.getMessage());
            return null;
        }
    }
    
    // Método para testar a conexão
    public static void testarConexao() {
        try (Connection conn = getConexao()) {
            if (conn != null) {
                System.out.println("✅ Conexão com banco de dados OK!");
            } else {
                System.out.println("❌ Falha na conexão com banco de dados!");
            }
        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}