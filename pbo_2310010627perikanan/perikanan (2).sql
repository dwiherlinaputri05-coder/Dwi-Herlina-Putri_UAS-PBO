-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 12, 2025 at 10:19 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `perikanan`
--

-- --------------------------------------------------------

--
-- Table structure for table `budidaya`
--

CREATE TABLE `budidaya` (
  `id_budidaya` int(10) NOT NULL,
  `jenis_budidaya` varchar(100) DEFAULT NULL,
  `lokasi` varchar(100) DEFAULT NULL,
  `hasil` double DEFAULT NULL,
  `tahun` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `budidaya`
--

INSERT INTO `budidaya` (`id_budidaya`, `jenis_budidaya`, `lokasi`, `hasil`, `tahun`) VALUES
(1, 'Tambak Ikan Bandeng', 'Kapuk, Jakarta', 45000, 2024),
(2, 'Kolam Lele', 'Banjarmasin, Kalimantan Selatan', 120000, 2024),
(3, 'Keramba Jaring Apung', 'Danau Toba, Sumatera Utara', 85000, 2025);

-- --------------------------------------------------------

--
-- Table structure for table `ekosistem`
--

CREATE TABLE `ekosistem` (
  `id_ekosistem` int(10) NOT NULL,
  `jenis_ekosistem` varchar(100) DEFAULT NULL,
  `lokasi` varchar(100) DEFAULT NULL,
  `deskripsi` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `ekosistem`
--

INSERT INTO `ekosistem` (`id_ekosistem`, `jenis_ekosistem`, `lokasi`, `deskripsi`) VALUES
(1, 'Mangrove', 'Muara Sungai Barito, Banjarmasin', 'Ekosistem mangrove yang kaya akan biodiversity dan menjadi tempat pemijahan ikan'),
(2, 'Terumbu Karang', 'Pulau Derawan, Kalimantan Timur', 'Terumbu karang sehat dengan berbagai spesies ikan karang yang langka'),
(3, 'Rawa Gambut', 'Kalimantan Tengah', 'Rawa gambut yang menjadi habitat alami ikan liar dan burung air');

-- --------------------------------------------------------

--
-- Table structure for table `ikan`
--

CREATE TABLE `ikan` (
  `id_ikan` int(10) NOT NULL,
  `nama_ikan` varchar(100) NOT NULL,
  `jenis_ikan` varchar(50) DEFAULT NULL,
  `produksi_tahun` double DEFAULT NULL,
  `deskripsi` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `ikan`
--

INSERT INTO `ikan` (`id_ikan`, `nama_ikan`, `jenis_ikan`, `produksi_tahun`, `deskripsi`) VALUES
(1, 'nila', 'sungai', 2020, 'nila sungai baru'),
(2, 'Lele', 'air tawar', 5000, 'Lele lokal berkualitas tinggi'),
(3, 'Mujair', 'air tawar', 3500, 'Mujair hasil budidaya kolam');

-- --------------------------------------------------------

--
-- Table structure for table `tangkap`
--

CREATE TABLE `tangkap` (
  `id_tangkap` int(10) NOT NULL,
  `alat_tangkap` varchar(100) DEFAULT NULL,
  `armada` varchar(100) DEFAULT NULL,
  `jumlah_nelayan` int(11) DEFAULT NULL,
  `tahun` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tangkap`
--

INSERT INTO `tangkap` (`id_tangkap`, `alat_tangkap`, `armada`, `jumlah_nelayan`, `tahun`) VALUES
(1, 'Jaring Insang', 'KM Maju Jaya', 15, 2024),
(2, 'Pancing', 'KM Sumber Rezeki', 8, 2024),
(3, 'Bubu', 'KM Mina Bahari', 12, 2025);

-- --------------------------------------------------------

--
-- Table structure for table `tbl_admin`
--

CREATE TABLE `tbl_admin` (
  `id_admin` int(10) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_admin`
--

INSERT INTO `tbl_admin` (`id_admin`, `username`, `password`) VALUES
(1, 'admin', 'admin123');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_saran`
--

CREATE TABLE `tbl_saran` (
  `id_saran` int(10) NOT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `isi_saran` text DEFAULT NULL,
  `tanggal` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `budidaya`
--
ALTER TABLE `budidaya`
  ADD PRIMARY KEY (`id_budidaya`);

--
-- Indexes for table `ekosistem`
--
ALTER TABLE `ekosistem`
  ADD PRIMARY KEY (`id_ekosistem`);

--
-- Indexes for table `ikan`
--
ALTER TABLE `ikan`
  ADD PRIMARY KEY (`id_ikan`);

--
-- Indexes for table `tangkap`
--
ALTER TABLE `tangkap`
  ADD PRIMARY KEY (`id_tangkap`);

--
-- Indexes for table `tbl_admin`
--
ALTER TABLE `tbl_admin`
  ADD PRIMARY KEY (`id_admin`);

--
-- Indexes for table `tbl_saran`
--
ALTER TABLE `tbl_saran`
  ADD PRIMARY KEY (`id_saran`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `budidaya`
--
ALTER TABLE `budidaya`
  MODIFY `id_budidaya` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `ekosistem`
--
ALTER TABLE `ekosistem`
  MODIFY `id_ekosistem` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `ikan`
--
ALTER TABLE `ikan`
  MODIFY `id_ikan` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `tangkap`
--
ALTER TABLE `tangkap`
  MODIFY `id_tangkap` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `tbl_admin`
--
ALTER TABLE `tbl_admin`
  MODIFY `id_admin` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `tbl_saran`
--
ALTER TABLE `tbl_saran`
  MODIFY `id_saran` int(10) NOT NULL AUTO_INCREMENT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
