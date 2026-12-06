-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 06, 2026 at 06:53 PM
-- Server version: 10.11.19-MariaDB
-- PHP Version: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;


CREATE DATABASE IF NOT EXISTS chelitas_record;
USE chelitas_record;


--
-- Database: `chelitas_record`
--

-- --------------------------------------------------------

--
-- Table structure for table `album_digital`
--

CREATE TABLE `album_digital` (
  `codigo` varchar(8) NOT NULL,
  `formato` varchar(10) NOT NULL,
  `tamano_mb` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `album_digital`
--

INSERT INTO `album_digital` (`codigo`, `formato`, `tamano_mb`) VALUES
('DIG-0001', 'FLAC', 800);

-- --------------------------------------------------------

--
-- Table structure for table `casete`
--

CREATE TABLE `casete` (
  `codigo` varchar(8) NOT NULL,
  `tipo_cinta` varchar(20) NOT NULL,
  `duracion_min` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `casete`
--

INSERT INTO `casete` (`codigo`, `tipo_cinta`, `duracion_min`) VALUES
('CAS-0001', 'Metal', 45);

-- --------------------------------------------------------

--
-- Table structure for table `cd`
--

CREATE TABLE `cd` (
  `codigo` varchar(8) NOT NULL,
  `cantidad_discos` int(11) NOT NULL,
  `edicion` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `cd`
--

INSERT INTO `cd` (`codigo`, `cantidad_discos`, `edicion`) VALUES
('CD-0001', 2, 'Limitada');

-- --------------------------------------------------------

--
-- Table structure for table `producto`
--

CREATE TABLE `producto` (
  `codigo` varchar(8) NOT NULL,
  `tipo` varchar(15) NOT NULL,
  `titulo` varchar(100) NOT NULL,
  `artista` varchar(80) NOT NULL,
  `anio_lanzamiento` int(11) NOT NULL,
  `precio_base` decimal(10,2) NOT NULL,
  `estado` varchar(15) NOT NULL,
  `id_proveedor` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `producto`
--

INSERT INTO `producto` (`codigo`, `tipo`, `titulo`, `artista`, `anio_lanzamiento`, `precio_base`, `estado`, `id_proveedor`) VALUES
('CAS-0001', 'CASETE', 'Nevermind', 'Nirvana', 1991, 8000.00, 'INGRESADO', 1),
('CD-0001', 'CD', 'Abbey Road', 'The Beatles', 1969, 10000.00, 'DISPONIBLE', 1),
('DIG-0001', 'DIGITAL', 'Random Access Memories', 'Daft Punk', 2013, 5000.00, 'INGRESADO', 1),
('VIN-0001', 'VINILO', 'Thriller', 'Michael Jackson', 1982, 15000.00, 'INGRESADO', 1);

-- --------------------------------------------------------

--
-- Table structure for table `proveedor`
--

CREATE TABLE `proveedor` (
  `id_proveedor` int(11) NOT NULL,
  `nombre` varchar(80) NOT NULL,
  `pais` varchar(40) DEFAULT NULL,
  `telefono` varchar(15) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `proveedor`
--

INSERT INTO `proveedor` (`id_proveedor`, `nombre`, `pais`, `telefono`) VALUES
(1, 'Discos Sur', 'Chile', '912345678');

-- --------------------------------------------------------

--
-- Table structure for table `usuario`
--

CREATE TABLE `usuario` (
  `id_usuario` int(11) NOT NULL,
  `nombre_usuario` varchar(40) NOT NULL,
  `contrasena` varchar(60) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `usuario`
--

INSERT INTO `usuario` (`id_usuario`, `nombre_usuario`, `contrasena`) VALUES
(1, 'vittoco', 'jose12');

-- --------------------------------------------------------

--
-- Table structure for table `vinilo`
--

CREATE TABLE `vinilo` (
  `codigo` varchar(8) NOT NULL,
  `rpm` int(11) NOT NULL,
  `pulgadas` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `vinilo`
--

INSERT INTO `vinilo` (`codigo`, `rpm`, `pulgadas`) VALUES
('VIN-0001', 33, 12);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `album_digital`
--
ALTER TABLE `album_digital`
  ADD PRIMARY KEY (`codigo`);

--
-- Indexes for table `casete`
--
ALTER TABLE `casete`
  ADD PRIMARY KEY (`codigo`);

--
-- Indexes for table `cd`
--
ALTER TABLE `cd`
  ADD PRIMARY KEY (`codigo`);

--
-- Indexes for table `producto`
--
ALTER TABLE `producto`
  ADD PRIMARY KEY (`codigo`),
  ADD KEY `id_proveedor` (`id_proveedor`);

--
-- Indexes for table `proveedor`
--
ALTER TABLE `proveedor`
  ADD PRIMARY KEY (`id_proveedor`);

--
-- Indexes for table `usuario`
--
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`id_usuario`),
  ADD UNIQUE KEY `nombre_usuario` (`nombre_usuario`);

--
-- Indexes for table `vinilo`
--
ALTER TABLE `vinilo`
  ADD PRIMARY KEY (`codigo`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `proveedor`
--
ALTER TABLE `proveedor`
  MODIFY `id_proveedor` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `usuario`
--
ALTER TABLE `usuario`
  MODIFY `id_usuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `album_digital`
--
ALTER TABLE `album_digital`
  ADD CONSTRAINT `album_digital_ibfk_1` FOREIGN KEY (`codigo`) REFERENCES `producto` (`codigo`) ON DELETE CASCADE;

--
-- Constraints for table `casete`
--
ALTER TABLE `casete`
  ADD CONSTRAINT `casete_ibfk_1` FOREIGN KEY (`codigo`) REFERENCES `producto` (`codigo`) ON DELETE CASCADE;

--
-- Constraints for table `cd`
--
ALTER TABLE `cd`
  ADD CONSTRAINT `cd_ibfk_1` FOREIGN KEY (`codigo`) REFERENCES `producto` (`codigo`) ON DELETE CASCADE;

--
-- Constraints for table `producto`
--
ALTER TABLE `producto`
  ADD CONSTRAINT `producto_ibfk_1` FOREIGN KEY (`id_proveedor`) REFERENCES `proveedor` (`id_proveedor`);

--
-- Constraints for table `vinilo`
--
ALTER TABLE `vinilo`
  ADD CONSTRAINT `vinilo_ibfk_1` FOREIGN KEY (`codigo`) REFERENCES `producto` (`codigo`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
