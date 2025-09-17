package com.mvc.crud.service;

import com.mvc.crud.model.Barang;
import com.mvc.crud.model.Transaksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class TransaksiService {

    private final String INSERT_SQL = "insert into transaksi(id, barang_id, jenis, jumlah, waktu_transaksi) values (?, ?, ?, ?, ?);";
    private final String SELECT_SQL = "select * from transaksi limit ?, ?";
    private final String SELECT_ONE_SQL = "select * from transaksi where id = ?;";
    private final String COUNT_SQL = "select count(id) as total from transaksi";

    public void insert(Transaksi transaksi) {
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(INSERT_SQL)) {
            statement.setString(1, transaksi.getId());
            statement.setString(2, transaksi.getNama().getId());
            statement.setString(3, transaksi.getJenis());
            statement.setInt(4, transaksi.getJumlah());
            statement.setTimestamp(5, new Timestamp(transaksi.getWaktuTransaksi().getTime()));
            statement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(TransaksiService.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Transaksi> select(int skip, int max) {
        List<Transaksi> list = new ArrayList<>(max);
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(SELECT_SQL)) {
            statement.setInt(1, skip);
            statement.setInt(2, max);
            try (ResultSet rs = statement.executeQuery()) {
                while (rs.next()) {
                    Transaksi trx = new Transaksi();
                    trx.setId(rs.getString("id"));

                    Barang barang = DatabaseHelper.getBarangService().select(rs.getString("barang_id"));
                    trx.setBarang(barang);

                    trx.setJenis(rs.getString("jenis"));
                    trx.setStok(rs.getInt("jumlah"));
                    trx.setWaktuTransaksi(rs.getTimestamp("waktu_transaksi"));
                    list.add(trx);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(TransaksiService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return list;
        }
    }

    public Transaksi select(String id) {
        Transaksi trx = null;
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(SELECT_ONE_SQL)) {
            statement.setString(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    trx = new Transaksi();
                    trx.setId(rs.getString("id"));

                    Barang barang = DatabaseHelper.getBarangService().select(rs.getString("barang_id"));
                    trx.setBarang(barang);

                    trx.setJenis(rs.getString("jenis"));
                    trx.setJumlah(rs.getInt("jumlah"));
                    trx.setWaktuTransaksi(rs.getTimestamp("waktu_transaksi"));
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(TransaksiService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return trx;
        }
    }

    public Long count() {
        Long total = 0L;
        try (PreparedStatement statement = DatabaseHelper.getConnection().prepareStatement(COUNT_SQL);
             ResultSet rs = statement.executeQuery()) {
            if (rs.next()) {
                total = rs.getLong("total");
            }
        } catch (SQLException ex) {
            Logger.getLogger(TransaksiService.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            return total;
        }
    }
}