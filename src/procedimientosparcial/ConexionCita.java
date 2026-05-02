/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package procedimientosparcial;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author benny
 */
public class ConexionCita {
    public static Connection conn;
    public static final String URL = "jdbc:mysql://localhost:3306/parcial2?useSSL=false&serverTimezone=UTC";
    public static final String USER = "root";
    public static final String PASS= "SamsungOn5";
    
    public static Connection getConexion(){
        try{
            if(conn==null || conn.isClosed()){
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(URL, USER, PASS);
                System.out.println("Conexión exitosa");
            }
        } catch (ClassNotFoundException | SQLException e) {
             System.out.println("Error de conexión: " + e.getMessage());
        }
        return conn;
    }
}
