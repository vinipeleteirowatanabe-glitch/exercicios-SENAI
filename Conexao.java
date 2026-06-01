package Ex53;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Aluno
 */
public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/testejava_db";

    private static final String USER = "root";

    private static final String PASSWORD = "Senai@118"; 

    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection (URL, USER, PASSWORD) ;
    }
}
