/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mvc.crud.action.pengguna;

import com.mvc.crud.action.ActionInterface;
import com.mvc.crud.model.Pengguna;
import com.mvc.crud.service.DatabaseHelper;
import com.mvc.crud.service.PenggunaService;
import jakarta.servlet.http.HttpServletRequest; 

/**
 *
 * @author Lenovo
 */
public class GoHapusPenggunaAction implements ActionInterface {
    @Override
    public String execute(HttpServletRequest request) {
        
        PenggunaService service = DatabaseHelper.getPenggunaService();
        String idPengguna = request.getParameter("idPengguna");
        
        
        Pengguna pengguna = new Pengguna();
        pengguna.setId(idPengguna);
        
        service.delete(pengguna);
        
        
        request.setAttribute("msg", "Hapus Data Berhasil");
        return "controller?action=GoKategori";
    }
}
