/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mvc.crud.service;


import com.mvc.crud.model.Pengguna;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Dany
 */
public class PenggunaService {

    PenggunaService() {
    }
//    private final String INSERT_SQL = "insert into pengguna(id, nama, sandi, tanggal_lahir, telepon, alamat, waktu_dibuat) values (?, ?, ?, ?, ?, ?, ?);";
//    private final String UPDATE_SQL = "update pengguna set nama = ?, sandi=password(?), tanggal_lahir=?, telepon=?, alamat=?, waktu_diubah = ? where id = ?;";
//    private final String DELETE_SQL = "delete from pengguna where id = ?;";
//    private final String SELECT_SQL = "select id, nama, sandi, tanggal_lahir, telepon, alamat, waktu_dibuat, waktu_diubah from pengguna limit ?, ?";
//    private final String COUNT_SQL = "select count(id) as total from pengguna";
    private final String SELECT_ONE_SQL = "select id, nama, sandi  from pengguna where id = ?;";
    private final String SELECT_ONE_LOGIN_SQL = "select id, nama, sandi, tanggal_lahir, telepon, alamat, waktu_dibuat, waktu_diubah from pengguna where id = ? and sandi = password(?);";

//    public void insert(Pengguna pengguna) {
//        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(INSERT_SQL)) {
//
//            statement.setString(1, pengguna.getId());
//            statement.setString(2, pengguna.getNama());
//            statement.setString(3, pengguna.getSandi());
//
//            statement.executeUpdate();
//        } catch (SQLException ex) {
//            Logger.getLogger(PenggunaService.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//
//    public void update(Pengguna pengguna) {
//        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(UPDATE_SQL)) {
//
//            statement.setString(1, pengguna.getNama());
//            statement.setString(2, pengguna.getSandi());
//            statement.setString(7, pengguna.getId());
//            statement.executeUpdate();
//        } catch (SQLException ex) {
//            Logger.getLogger(PenggunaService.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//
//    public void delete(Pengguna pengguna) {
//        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(DELETE_SQL)) {
//
//            statement.setString(1, pengguna.getId());
//
//            statement.executeUpdate();
//        } catch (SQLException ex) {
//            Logger.getLogger(PenggunaService.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//
//    public List<Pengguna> select(int skip, int max) {
//        ArrayList<Pengguna> list = new ArrayList<>(max);
//        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(SELECT_SQL);) {
//
//            statement.setInt(1, skip);
//            statement.setInt(2, max);
//
//            try (ResultSet resultSet = statement.executeQuery()) {
//                while (resultSet.next()) {
//                    Pengguna pengguna = new Pengguna();
//                    pengguna.setId(resultSet.getString("id"));
//                    pengguna.setNama(resultSet.getString("nama"));
//                    pengguna.setSandi(resultSet.getString("sandi"));
//                    list.add(pengguna);
//                }
//            }
//
//        } catch (SQLException ex) {
//            Logger.getLogger(PenggunaService.class.getName()).log(Level.SEVERE, null, ex);
//        } finally {
//            return list;
//        }
//    }
//
//    public Long count() {
//        Long total = 0L;
//        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(COUNT_SQL);
//                ResultSet resultSet = statement.executeQuery()) {
//
//            if (resultSet.next()) {
//                total = resultSet.getLong("total");
//            }
//
//        } catch (SQLException ex) {
//            Logger.getLogger(PenggunaService.class.getName()).log(Level.SEVERE, null, ex);
//        } finally {
//            return total;
//        }
//    }
//
    public Pengguna select(String id) {
        Pengguna pengguna = null;
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(SELECT_ONE_SQL);) {

            statement.setString(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    pengguna = new Pengguna();
                    pengguna.setId(resultSet.getString("id"));
                    pengguna.setNama(resultSet.getString("nama"));
                    pengguna.setSandi(resultSet.getString("sandi"));
                }
            }

        } catch (SQLException ex) {
            Logger.getLogger(PenggunaService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return pengguna;
        }
    }

    public Pengguna login(String id, String sandi) {
        Pengguna pengguna = null;
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(SELECT_ONE_LOGIN_SQL);) {

            statement.setString(1, id);
            statement.setString(2, sandi);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    pengguna = new Pengguna();
                    pengguna.setId(resultSet.getString("id"));
                    pengguna.setNama(resultSet.getString("nama"));
                    pengguna.setSandi(resultSet.getString("sandi"));
                }
            }

        } catch (SQLException ex) {
            Logger.getLogger(PenggunaService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return pengguna;
        }
    }
}
