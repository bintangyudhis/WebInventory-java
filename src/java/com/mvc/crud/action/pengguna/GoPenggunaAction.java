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
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class GoPenggunaAction implements ActionInterface {
    
    @Override
    public String execute(HttpServletRequest request) {
        
        PenggunaService service = DatabaseHelper.getPenggunaService();
        List<Pengguna> pengguna = service.select(0, 100);
        request.setAttribute("pengguna", pengguna);
        
        return "pengguna/pengguna.jsp";
    
    }
}
