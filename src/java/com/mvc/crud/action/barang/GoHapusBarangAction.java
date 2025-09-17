/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mvc.crud.action.barang;

import com.mvc.crud.action.ActionInterface;
import com.mvc.crud.model.Barang;
import com.mvc.crud.service.BarangService;
import com.mvc.crud.service.DatabaseHelper;
import jakarta.servlet.http.HttpServletRequest;

/**
 *
 * @author Lenovo
 */
public class GoHapusBarangAction implements ActionInterface {
    
    @Override
    public String execute(HttpServletRequest request) {
        BarangService service=DatabaseHelper.getBarangService();
        String idBarang = request.getParameter("idBarang");
        
        
        Barang barang=new Barang();
        barang.setId(idBarang);
        
        service.delete(barang);
        
        
        request.setAttribute("msg", "Hapus Data Berhasil");
        return "controller?action=GoBarang";
    }
    
}
