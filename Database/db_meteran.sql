-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3307:4306
-- Waktu pembuatan: 12 Jan 2026 pada 09.56
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_meteran`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `meteran_baru`
--

CREATE TABLE `meteran_baru` (
  `id` int(11) NOT NULL,
  `jenis` varchar(10) DEFAULT NULL,
  `bulan` varchar(20) DEFAULT NULL,
  `angka_awal` int(11) DEFAULT NULL,
  `angka_akhir` int(11) DEFAULT NULL,
  `selisih` int(11) DEFAULT NULL,
  `biaya` double DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `meteran_baru`
--

INSERT INTO `meteran_baru` (`id`, `jenis`, `bulan`, `angka_awal`, `angka_akhir`, `selisih`, `biaya`, `created_at`) VALUES
(2, 'Listrik', '11', 200, 2000, 1800, 2700000, '2026-01-11 11:12:47'),
(7, 'Air', '07', 60, 80, 20, 15000, '2026-01-11 11:37:04'),
(8, 'Listrik', '06', 40, 50, 10, 15000, '2026-01-11 11:43:24'),
(9, 'Air', '09', 120, 430, 310, 232500, '2026-01-12 06:08:17'),
(10, 'Listrik', '08', 20, 30, 10, 15000, '2026-01-12 06:28:07'),
(11, 'Air', '01', 90, 100, 10, 7500, '2026-01-12 06:34:53'),
(12, 'Listrik', '5', 123, 100, -23, -34500, '2026-01-12 08:03:48'),
(13, 'Air', '3', 90, 80, -10, -7500, '2026-01-12 08:04:01'),
(14, 'Listrik', '5', 3433, 2, -3431, -5146500, '2026-01-12 08:04:19'),
(15, 'Listrik', '2', 222, 2, -220, -330000, '2026-01-12 08:04:25'),
(16, 'Listrik', '2', 222, 2, -220, -330000, '2026-01-12 08:04:35');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `meteran_baru`
--
ALTER TABLE `meteran_baru`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `meteran_baru`
--
ALTER TABLE `meteran_baru`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=17;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
