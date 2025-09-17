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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class SavePenggunaAction implements ActionInterface {

    @Override
    public String execute(HttpServletRequest request) {

        PenggunaService service = DatabaseHelper.getPenggunaService();

        Pengguna pengguna = new Pengguna();
        pengguna.setKode(request.getParameter("kode"));
        pengguna.setSandi(request.getParameter("sandi"));
        pengguna.setNama(request.getParameter("nama"));

        // Konversi String ke Date
        String tglParam = request.getParameter("tanggalLahir");
        if (tglParam != null && !tglParam.isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // format sesuai input HTML
                Date tanggal = sdf.parse(tglParam);
                pengguna.setTanggalLahir(tanggal);
            } catch (ParseException e) {
                e.printStackTrace(); // bisa diganti log error jika perlu
            }
        } else {
            pengguna.setTanggalLahir(null); // atau tangani sesuai kebutuhan
        }
        
        pengguna.setTelepon(request.getParameter("telepon"));
        pengguna.setAlamat(request.getParameter("alamat"));

        pengguna.setWaktuDibuat(new Date());
        service.insert(pengguna);

        request.setAttribute("msg", "Tambah Data Berhasil");
        return "controller?action=GoPengguna";

    }
}
