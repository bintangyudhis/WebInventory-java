/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mvc.crud.service;



import com.mysql.cj.jdbc.MysqlDataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Dany
 */
public class DatabaseHelper {

    private static Connection connection;
    private static KategoriService kategoriService;
    private static BarangService barangService;
    private static PenggunaService penggunaService;

    public static KategoriService getKategoriService() {
        if (kategoriService == null) {
            kategoriService = new KategoriService();
        }
        return kategoriService;
    }

    public static BarangService getBarangService() {
        if (barangService == null) {
            barangService = new BarangService();
        }
        return barangService;
    }

    public static PenggunaService getPenggunaService() {
        if (penggunaService == null) {
            penggunaService = new PenggunaService();
        }
        return penggunaService;
    }

    public static Connection getConnection() {
        if (connection == null) {
            try {
                
                MysqlDataSource dataSource = new MysqlDataSource();
                dataSource.setUser("root");
                dataSource.setPassword("");
                dataSource.setServerName("localhost");
                dataSource.setPort(3306);
                dataSource.setDatabaseName("barang_db");

                connection = dataSource.getConnection();
            } catch (SQLException ex  ) {
                Logger.getLogger(DatabaseHelper.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return connection;
    }
}
