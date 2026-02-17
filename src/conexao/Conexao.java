package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    private static final String URL = "jdbc:mysql://localhost:3306/oficina_mecanica";
    private static final String USER = "root";
    private static final String PASSWORD = "hugo353637";
    
    private static Connection conn;
    
    public static Connection getConexao() {
        try {
            // Adicione esta linha para carregar o driver explicitamente
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✅ Conexão realizada com sucesso!");
            }
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver JDBC não encontrado: " + e.getMessage());
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("❌ Erro ao conectar ao banco de dados: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    public static void fecharConexao() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("🔌 Conexão fechada com sucesso!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}