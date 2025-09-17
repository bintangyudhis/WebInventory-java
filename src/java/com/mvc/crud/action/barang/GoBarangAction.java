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
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class GoBarangAction implements ActionInterface {
    
    @Override
    public String execute(HttpServletRequest request) {
        
        BarangService service = DatabaseHelper.getBarangService();
        List<Barang> barang = service.select(0, 100);
        request.setAttribute("barangs", barang);
        
        return "barang/barang.jsp";
    }
}
