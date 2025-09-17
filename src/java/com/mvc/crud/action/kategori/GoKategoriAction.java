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
import java.util.List;

/**
 *
 * @author dany
 */
public class GoKategoriAction implements ActionInterface{

    @Override
    public String execute(HttpServletRequest request) {
        
        KategoriService service = DatabaseHelper.getKategoriService();
        List<Kategori> kategori = service.select(0, 100);
        request.setAttribute("categories", kategori);
        
        return "kategori/kategori.jsp";
    }
    
}
