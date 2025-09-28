package dao;
import java.sql.Connection;
import java.sql.DriverManager;
 
public class Conexao {
    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/farmacia2",
                "root", 
                "Daniel124666" 
            );
        } catch (Exception e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }

}
