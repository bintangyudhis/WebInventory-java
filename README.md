# Web Inventory Java

Aplikasi web untuk mengelola inventaris gudang. Aplikasi ini dibangun dengan Java Servlet dan JSP mengikuti pola MVC, dengan satu servlet pengendali yang meneruskan request ke kelas action berdasarkan parameter. Data tersimpan di database MySQL atau MariaDB. Proyek ini dibuat sebagai tugas kuliah pemrograman web berbasis Java.

## Fitur

- Halaman beranda sebagai titik masuk aplikasi.
- Kelola barang: lihat daftar, tambah, ubah, dan hapus barang. Setiap barang memiliki kode, nama, harga, stok, dan kategori.
- Kelola kategori: lihat daftar, tambah, ubah, dan hapus kategori barang.
- Kelola pengguna: lihat daftar, tambah, dan hapus pengguna.
- Routing action terpusat di file `conf.properties`, sehingga pemetaan URL ke kelas action mudah diubah.

## Teknologi

- Java 23 (sesuai konfigurasi proyek)
- Jakarta Servlet dan JSP dengan JSTL 3.0
- MySQL Connector/J 9.2.0
- MySQL atau MariaDB
- Apache Ant dan NetBeans sebagai sistem build
- Server aplikasi yang mendukung Jakarta EE, misalnya Apache Tomcat 10 atau GlassFish

## Cara Instalasi

Prasyarat:

- JDK 23
- Apache Ant dan NetBeans (opsional, untuk membuka proyek)
- MySQL atau MariaDB yang berjalan di localhost port 3306
- Apache Tomcat 10 atau server Jakarta EE lain

Langkah:

1. Clone repositori ini.
2. Buat database dan isi strukturnya dari dump SQL yang tersedia:

   ```bash
   mysql -u root -e "CREATE DATABASE barang_db;"
   mysql -u root barang_db < src/java/com/mvc/crud/service/barang_db.sql
   ```

   Koneksi bawaan memakai user `root` tanpa kata sandi. Jika konfigurasi database Anda berbeda, sesuaikan di `src/java/com/mvc/crud/service/DatabaseHelper.java`.

3. Buka folder proyek di NetBeans, atau build langsung dengan Ant:

   ```bash
   ant
   ```

## Cara Menjalankan

1. Deploy file WAR hasil build ke server Tomcat, atau jalankan proyek dari NetBeans dengan target server yang sudah dikonfigurasi.
2. Buka aplikasi di browser melalui alamat konteks proyek, misalnya `http://localhost:8080/web-inventory-java/`.
3. Halaman `index.jsp` akan meneruskan ke `controller?action=GoHome`. Navigasi ke data barang, kategori, dan pengguna tersedia di navbar.

Struktur utama proyek:

- `src/java/com/mvc/crud/controller` berisi servlet pengendali.
- `src/java/com/mvc/crud/action` berisi kelas action untuk setiap halaman.
- `src/java/com/mvc/crud/model` berisi model data barang, kategori, pengguna, dan transaksi.
- `src/java/com/mvc/crud/service` berisi logika akses database.
- `web/WEB-INF/page` berisi halaman JSP.

## Lisensi

Proyek ini memakai lisensi MIT. Lihat berkas [LICENSE](LICENSE) untuk teks lengkapnya.
