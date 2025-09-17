<%-- 
    Document   : kategori
    Created on : 26 May 2025, 21.35.18
    Author     : dany
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Halaman Pengguna</title>
        <%@include file="../../component/allcss.jsp" %>
    </head>
    <body>

        <%@include file="../../component/navbar.jsp" %>
        <div class="container">
            <p class="h2 text-center">Data Pengguna</p>
            <form action="controller?action=SavePenggunaAction" method="POST" class="needs-validation" novalidate>
                <div class="mb-3">
                    <label for="kode" class="form-label">Kode</label>
                    <input class="form-control" id="kode" name="kode">
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Sandi</label>
                    <input class="form-control" id="sandi" name="sandi" rows="3"></input>
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Nama</label>
                    <input class="form-control" id="nama" name="nama" rows="3"></input>
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Tanggal Lahir</label>
                    <input type="date" class="form-control" id="tanggalLahir" name="tanggalLahir"></input>
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Telepon</label>
                    <input class="form-control" id="telepon" name="telepon" rows="3"></input>
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Alamat</label>
                    <input class="form-control" id="alamat" name="alamat" rows="3"></input>
                </div>
                <div class="d-grid gap-2">
                    <button type="submit" class="btn btn-primary">Kirim</button>
                    <button type="reset" class="btn btn-secondary">Reset</button>
                </div>
            </form>
        </div>
        <%@include file="../../component/footer.jsp" %>
    </body>
</html>
