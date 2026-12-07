import java.sql.*;

public class PersonagemDAO {
    private String url = "jdbc:mysql://localhost:3306/guilda";
    private String usuario = "root";
    private String senha = "root";

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(url, usuario, senha);
    }

    public void testarConexao() {
        try (Connection conexao = conectar()) {
            System.out.println("Conectado ao banco, OH YES!");
        } catch (SQLException e) {
            System.out.println("Erro no banco: " + e.getMessage());
        }
    }
}
