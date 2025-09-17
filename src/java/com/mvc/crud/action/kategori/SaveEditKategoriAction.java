/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mvc.crud.action.kategori;

import com.mvc.crud.action.ActionInterface;
import com.mvc.crud.model.Kategori;
import com.mvc.crud.service.DatabaseHelper;
import com.mvc.crud.service.KategoriService;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Date;

/**
 *
 * @author dany
 */
public class SaveEditKategoriAction implements ActionInterface{

    @Override
    public String execute(HttpServletRequest request) {
        
        KategoriService service=DatabaseHelper.getKategoriService();
        
        Kategori kategori=new Kategori();
        kategori.setKode(request.getParameter("kode"));
        kategori.setNama(request.getParameter("nama"));
        kategori.setWaktuDiubah(new Date());
        service.update(kategori);
        
        request.setAttribute("msg", "Ubah Data Berhasil");
        return "controller?action=GoKategori";
        
    }
    
}
