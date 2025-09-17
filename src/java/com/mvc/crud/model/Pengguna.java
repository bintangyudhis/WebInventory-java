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
public class Pengguna implements Serializable {

    
    private String id;
    
    private String nama;
    
    private String sandi;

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

    public String getSandi() {
        return sandi;
    }

    public void setSandi(String sandi) {
        this.sandi = sandi;
    }

    
 

    @Override
    public String toString() {
        return "Pengguna{" + "id=" + id + ", sandi=" + sandi + ", nama=" + nama + '}';
    }
} 
