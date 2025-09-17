/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mvc.crud.action.barang;

import com.mvc.crud.action.ActionInterface;
import com.mvc.crud.model.Barang;
import com.mvc.crud.model.Kategori;
import com.mvc.crud.service.BarangService;
import com.mvc.crud.service.DatabaseHelper;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class SaveEditBarangAction implements ActionInterface {
    @Override
    public String execute(HttpServletRequest request) {
        
        BarangService service=DatabaseHelper.getBarangService();
        
        Barang barang=new Barang();
        barang.setId(request.getParameter("id"));
        barang.setNama(request.getParameter("nama"));
        barang.setStok(Integer.valueOf(request.getParameter("stok")));
        
        Kategori kategori = DatabaseHelper.getKategoriService().select(request.getParameter("kategori"));
        
        barang.setKategori(kategori);
        
        barang.setWaktuDibuat(new Date());
        barang.setWaktuDiubah(new Date());
        service.update(barang);
        
        request.setAttribute("msg", "Tambah Data Berhasil");
        return "controller?action=GoBarang";
        
    }
}
