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
        <title>Halaman Kategori</title>
        <%@include file="../../component/allcss.jsp" %>
    </head>
    <body>

        <%@include file="../../component/navbar.jsp" %>
        <div class="container">
            <p class="h2 text-center">Data Kategori</p>
            <form action="controller?action=SaveKategoriAction" method="POST" class="needs-validation" novalidate>
                <div class="mb-3">
                    <label for="kode" class="form-label">Kode</label>
                    <input class="form-control" id="kode" name="kode">
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Nama Kategori</label>
                    <input class="form-control" id="nama" name="nama" rows="3"></input>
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
