/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mvc.crud.model;

import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class Transaksi {
    private int id;
    private int idBarang;
    private Kategori kategori;
    private Date tanggal;
    private String jenis;  // "MASUK" atau "KELUAR"
    private int jumlah;

    public Transaksi(int idBarang, Kategori kategori, Date tanggal, String jenis, int jumlah) {
        this.idBarang = idBarang;
        this.kategori = kategori;
        this.tanggal = tanggal;
        this.jenis = jenis;
        this.jumlah = jumlah;
    }

    public Transaksi(int id,int idBarang, Date tanggal, String jenis, int jumlah) {
        this.id = id;
        this.idBarang = idBarang;
        this.kategori = kategori;
        this.tanggal = tanggal;
        this.jenis = jenis;
        this.jumlah = jumlah;
    }

    public int getId() {
        return id;
    }

    public int getIdBarang() {
        return idBarang;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public String getJenis() {
        return jenis;
    }

    public int getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        return "Transaksi{id=" + id + ", idBarang=" + idBarang + ", tanggal=" + tanggal + ", jenis='" + jenis + "', jumlah=" + jumlah + '}';
    }
}
