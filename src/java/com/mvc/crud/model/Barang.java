/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mvc.crud.model;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Dany
 */
public class Barang implements Serializable {

    
    private String id;
    
    private String nama;
    
    private Integer stok;
    
    private Kategori kategori;
    
    private Date waktuDibuat;
    
    private Date waktuDiubah;

    public Kategori getKategori() {
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public Integer getStok() {
        return stok;
    }

    public void setStok(Integer stok) {
        this.stok = stok;
    }

    public Date getWaktuDibuat() {
        return waktuDibuat;
    }

    public void setWaktuDibuat(Date waktuDibuat) {
        this.waktuDibuat = waktuDibuat;
    }

    public Date getWaktuDiubah() {
        return waktuDiubah;
    }

    public void setWaktuDiubah(Date waktuDiubah) {
        this.waktuDiubah = waktuDiubah;
    }

    @Override
    public String toString() {
        return "Barang{" + "id=" + id + ", nama=" + nama + ", stok=" + stok + ", kategori=" + kategori + ", waktuDibuat=" + waktuDibuat + ", waktuDiubah=" + waktuDiubah + '}';
    }
}
