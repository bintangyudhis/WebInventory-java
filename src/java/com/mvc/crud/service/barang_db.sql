-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 29, 2024 at 03:56 AM
-- Server version: 10.4.24-MariaDB
-- PHP Version: 8.1.6

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `barang_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `barang`
--

CREATE TABLE `barang` (
  `kode` varchar(50) CHARACTER SET latin1 NOT NULL,
  `nama` varchar(50) CHARACTER SET latin1 NOT NULL,
  `harga` bigint(20) NOT NULL,
  `stok` int(11) NOT NULL,
  `kategori` varchar(50) CHARACTER SET latin1 NOT NULL,
  `waktu_dibuat` timestamp NOT NULL DEFAULT current_timestamp(),
  `waktu_diubah` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `barang`
--

INSERT INTO `barang` (`kode`, `nama`, `harga`, `stok`, `kategori`, `waktu_dibuat`, `waktu_diubah`) VALUES
('001', 'Sarimie', 4000, 100, '001', '2024-05-20 03:24:17', '2024-05-28 08:27:56'),
('002', 'Indomie', 5000, 200, '001', '2024-05-20 03:24:46', '2024-05-20 03:24:46'),
('003', 'Oreo', 20000, 100, '001', '2024-05-28 08:21:41', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `kategori`
--

CREATE TABLE `kategori` (
  `kode` varchar(50) CHARACTER SET latin1 NOT NULL,
  `nama` varchar(50) CHARACTER SET latin1 NOT NULL,
  `waktu_dibuat` timestamp NOT NULL DEFAULT current_timestamp(),
  `waktu_diubah` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=ucs2;

--
-- Dumping data for table `kategori`
--

INSERT INTO `kategori` (`kode`, `nama`, `waktu_dibuat`, `waktu_diubah`) VALUES
('001', 'Makanan Berat', '2024-05-20 02:48:34', '2024-05-27 07:07:00'),
('002', 'Minuman', '2024-05-20 02:49:08', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `pengguna`
--

CREATE TABLE `pengguna` (
  `kode` varchar(50) CHARACTER SET latin1 NOT NULL,
  `sandi` varchar(50) CHARACTER SET latin1 NOT NULL,
  `nama` varchar(50) CHARACTER SET latin1 NOT NULL,
  `tanggal_lahir` date NOT NULL,
  `telepon` varchar(20) CHARACTER SET latin1 NOT NULL,
  `alamat` text CHARACTER SET latin1 NOT NULL,
  `waktu_dibuat` timestamp NOT NULL DEFAULT current_timestamp(),
  `waktu_diubah` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

--
-- Dumping data for table `pengguna`
--

INSERT INTO `pengguna` (`kode`, `sandi`, `nama`, `tanggal_lahir`, `telepon`, `alamat`, `waktu_dibuat`, `waktu_diubah`) VALUES
('001', '*4ACFE3202A5FF5CF467898FC58AAB1D615029441', 'admin', '2005-05-13', '081227567973', 'Purwokerto', '2024-05-20 03:39:41', '2024-05-29 01:43:14'),
('002', '*D5D9F81F5542DE067FFF5FF7A4CA4BDD322C578F', 'user', '1992-05-28', '086373637', 'Purwokerto', '2024-05-28 08:51:35', NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `barang`
--
ALTER TABLE `barang`
  ADD PRIMARY KEY (`kode`),
  ADD KEY `kategori` (`kategori`);

--
-- Indexes for table `kategori`
--
ALTER TABLE `kategori`
  ADD PRIMARY KEY (`kode`);

--
-- Indexes for table `pengguna`
--
ALTER TABLE `pengguna`
  ADD PRIMARY KEY (`kode`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `barang`
--
ALTER TABLE `barang`
  ADD CONSTRAINT `barang_ibfk_1` FOREIGN KEY (`kategori`) REFERENCES `kategori` (`kode`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
