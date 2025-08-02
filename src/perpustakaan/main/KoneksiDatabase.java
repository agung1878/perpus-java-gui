/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpustakaan.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author lotusflower
 */
public class KoneksiDatabase {
    
    private static Connection mysqlkoneksi;

    public static Connection koneksiDB() {
        if (mysqlkoneksi == null) {
            try {
                String DB = "jdbc:mysql://localhost:3306/perpus_db"; // URL database
                String user = "root"; // User default
                String pass = ""; // Password default
                
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                mysqlkoneksi = DriverManager.getConnection(DB, user, pass);
//                JOptionPane.showMessageDialog(null, "Koneksi Berhasil"); // Uncomment untuk tes
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Koneksi ke Database Gagal: " + e.getMessage());
            }
        }
        return mysqlkoneksi;
    }
    
}
