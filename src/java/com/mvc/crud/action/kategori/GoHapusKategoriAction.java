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

/**
 *
 * @author dany
 */
public class GoHapusKategoriAction implements ActionInterface{

    @Override
    public String execute(HttpServletRequest request) {
        KategoriService service=DatabaseHelper.getKategoriService();
        String kodeKategori = request.getParameter("kodeKategori");
        
        
        Kategori kategori=new Kategori();
        kategori.setKode(kodeKategori);
        
        service.delete(kategori);
        
        
        request.setAttribute("msg", "Hapus Data Berhasil");
        return "controller?action=GoKategori";
    }
    
}
