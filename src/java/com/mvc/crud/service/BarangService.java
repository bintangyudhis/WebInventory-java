/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mvc.crud.service;

import com.mvc.crud.model.Barang;
import com.mvc.crud.model.Kategori;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Dany
 */
public class BarangService {

    BarangService() {
    }
    private final String INSERT_SQL = "insert into barang(id, nama, harga, stok, kategori, waktu_dibuat) values (?, ?, ?, ?, ?, ?);";
    private final String UPDATE_SQL = "update barang set nama = ?, harga = ?, stok = ?, kategori = ?, waktu_diubah = ? where id = ?;";
    private final String DELETE_SQL = "delete from barang where id = ?;";
    private final String SELECT_SQL = "select id, nama, harga, stok, kategori, waktu_dibuat, waktu_diubah from barang limit ?, ?";
    private final String COUNT_SQL = "select count(id) as total from barang";
    private final String SELECT_ONE_SQL = "select id, nama, harga, stok, kategori, waktu_dibuat, waktu_diubah from barang where id = ?;";

    public void insert(Barang barang) {
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(INSERT_SQL)) {

            statement.setString(1, barang.getId());
            statement.setString(2, barang.getNama());
            statement.setInt(3, barang.getStok());
            statement.setString(5, barang.getKategori().getId());
            statement.setTimestamp(6, new Timestamp(barang.getWaktuDibuat().getTime()));

            statement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(BarangService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void update(Barang barang) {
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(UPDATE_SQL)) {

            statement.setString(1, barang.getNama());
            statement.setInt(2, barang.getStok());
            statement.setString(4, barang.getKategori().getId());
            statement.setTimestamp(5, new Timestamp(barang.getWaktuDiubah().getTime()));
            statement.setString(6, barang.getId());

            statement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(BarangService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void delete(Barang barang) {
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(DELETE_SQL)) {

            statement.setString(1, barang.getId());

            statement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(BarangService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Barang> select(int skip, int max) {
        ArrayList<Barang> list = new ArrayList<>(max);
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(SELECT_SQL);) {

            statement.setInt(1, skip);
            statement.setInt(2, max);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Barang barang = new Barang();
                    barang.setId(resultSet.getString("id"));
                    barang.setNama(resultSet.getString("nama"));
                    barang.setStok(resultSet.getInt("stok"));

                    String idKategori = resultSet.getString("kategori");
                    Kategori kategori = (Kategori) DatabaseHelper.getKategoriService().select(idKategori);
                    barang.setKategori(kategori);

                    barang.setWaktuDibuat(resultSet.getTimestamp("waktu_dibuat"));
                    barang.setWaktuDiubah(resultSet.getTimestamp("waktu_diubah"));
                    list.add(barang);
                }
            }

        } catch (SQLException ex) {
            Logger.getLogger(BarangService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return list;
        }
    }

    public Long count() {
        Long total = 0L;
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(COUNT_SQL);
                ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                total = resultSet.getLong("total");
            }

        } catch (SQLException ex) {
            Logger.getLogger(BarangService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return total;
        }
    }

    public Barang select(String id) {
        Barang barang = null;
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(SELECT_ONE_SQL);) {

            statement.setString(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    barang = new Barang();
                    barang.setId(resultSet.getString("id"));
                    barang.setNama(resultSet.getString("nama"));
                    barang.setStok(resultSet.getInt("stok"));

                    String idKategori = resultSet.getString("kategori");
                    Kategori kategori = (Kategori) DatabaseHelper.getKategoriService().select(idKategori);
                    barang.setKategori(kategori);

                    barang.setWaktuDibuat(resultSet.getTimestamp("waktu_dibuat"));
                    barang.setWaktuDiubah(resultSet.getTimestamp("waktu_diubah"));
                }
            }

        } catch (SQLException ex) {
            Logger.getLogger(KategoriService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return barang;
        }
    }
}
