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
        <div class="container text-center">
            <p class="h2">Data Barang</p>
            <font color="green">${msg}</font>
            <div class="text-end">
                <a class="btn btn-primary" href="controller?action=GoTambahBarang" role="button">Tambah Baru</a> 
            </div>
            <table class="table table-striped table-hover">
                <thead>
                    <tr>
                        <th scope="col">Kode Barang</th>
                        <th scope="col">Nama barang</th>
                        <th scope="col">Harga Barang</th>
                        <th scope="col">Stok Barang</th>
                        <th scope="col">Kategori Barang</th>
                        <th scope="col">Waktu dibuat</th>
                        <th scope="col">Waktu diubah</th>
                        <th scope="col">Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="barang" items="${barangs}">
                        <tr>
                            <th scope="row">${barang.kode}</th>
                            <td>${barang.nama}</td>
                            <td>${barang.harga}</td>
                            <td>${barang.stok}</td>
                            <td>${barang.kategori}</td>
                            <td><fmt:formatDate value="${barang.waktuDibuat}" pattern="dd-MMMM-yyyy HH:mm:ss" /></td>
                            <td><fmt:formatDate value="${barang.waktuDiubah}" pattern="dd-MMMM-yyyy HH:mm:ss" /></td>
                            <td><a class="btn btn-primary" href="controller?action=GoUbahBarang&kodeBarang=${barang.kode}" role="button">Ubah</a> 
                                <a class="btn btn-danger" onclick="return confirm('Apakah Anda yakin ingin menghapus data ini?')" href="controller?action=GoHapusBarang&kodeBarang=${barang.kode}" role="button">Hapus</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
        <%@include file="../../component/footer.jsp" %>
    </body>

    <!-- Modal Konfirmasi -->
    <div class="modal fade" id="confirmDeleteModal" tabindex="-1" aria-labelledby="modalLabel" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="modalLabel">Konfirmasi Hapus</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Tutup"></button>
                </div>
                <div class="modal-body">
                    Apakah Anda yakin ingin menghapus data ini?
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Batal</button>
                    <a href="hapus-data?id=123" class="btn btn-danger">Ya, Hapus</a>
                </div>
            </div>
        </div>
    </div>
</html>
