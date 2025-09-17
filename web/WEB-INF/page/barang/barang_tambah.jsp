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
        <title>Halaman Barang</title>
        <%@include file="../../component/allcss.jsp" %>
    </head>
    <body>

        <%@include file="../../component/navbar.jsp" %>
        <div class="container">
            <p class="h2 text-center">Data Barang</p>
            <form action="controller?action=SaveBarangAction" method="POST" class="needs-validation" novalidate>
                <div class="mb-3">
                    <label for="kode" class="form-label">Kode Barang</label>
                    <input class="form-control" id="kode" name="kode">
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Nama Barang</label>
                    <input class="form-control" id="nama" name="nama" rows="3"></input>
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Harga Barang</label>
                    <input class="form-control" id="harga" name="harga" rows="3"></input>
                </div>
                <div class="mb-3">
                    <label for="nama" class="form-label">Stok Barang</label>
                    <input class="form-control" id="stok" name="stok" rows="3"></input>
                </div>
                <div class="mb-3">
                    <label for="kategori" class="form-label">Kategori Barang</label>
                    <select class="form-control" id="kategori" name="kategori">
                        <option value="">-- Pilih Kategori --</option>
                        <c:forEach var="k" items="${categories}">
                            <option value="${k.kode}">${k.nama}</option>
                        </c:forEach>
                    </select>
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
