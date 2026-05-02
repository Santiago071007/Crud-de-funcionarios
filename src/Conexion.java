import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/funcionarios_empresas";
    private static final String USER = "root";
    private static final String PASSWORD = "12345678"; // ← cambia esto

    public static Connection conectar() throws Exception {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado correctamente");
            return conn;
        } catch (SQLException e) {
            throw new Exception("Error en la conexión", e);
        }
    }
}