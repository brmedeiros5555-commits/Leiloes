import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Classe de conexão com o banco de dados MySQL
 * @author Adm
 */
public class ConexaoDB {
    
    /**
     * Conecta com o banco de dados
     * @return Connection - Conexão ativa com o banco
     */
    public static Connection conectar() {
        Connection conn = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost/uc11?user=root&password=");
            return conn;
            
        } catch (ClassNotFoundException erro) {
            JOptionPane.showMessageDialog(null, "Driver MySQL não encontrado: " + erro.getMessage());
            return null;
            
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados: " + erro.getMessage());
            return null;
        }
    }
}
