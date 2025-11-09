/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelas;
import  java.sql.Connection;
import  java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author luthfia
 */
public class koneksi {
    private Connection mysqlconfiq;
    public Connection confiqDB(){
        try {
            String url = "jdbc:mysql://localhost:3306/crudoop_202457201063";
            String user = "root";
            String pass = "";
            mysqlconfiq = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.err.println(e.getMessage());
    }
        return mysqlconfiq;
    }
    
}
    

