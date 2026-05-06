-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: sgpeluqueria
-- ------------------------------------------------------
-- Server version	8.0.45

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `facturas`
--

DROP TABLE IF EXISTS `facturas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `facturas` (
  `id_factura` int NOT NULL AUTO_INCREMENT,
  `fecha` date DEFAULT NULL,
  `id_servicio` int DEFAULT NULL,
  `id_persona` int DEFAULT NULL,
  PRIMARY KEY (`id_factura`),
  KEY `id_servicio` (`id_servicio`),
  KEY `id_persona` (`id_persona`),
  CONSTRAINT `facturas_ibfk_1` FOREIGN KEY (`id_servicio`) REFERENCES `servicios` (`id_servicio`),
  CONSTRAINT `facturas_ibfk_2` FOREIGN KEY (`id_persona`) REFERENCES `personas` (`id_persona`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `facturas`
--

LOCK TABLES `facturas` WRITE;
/*!40000 ALTER TABLE `facturas` DISABLE KEYS */;
INSERT INTO `facturas` VALUES (1,'2024-01-15',1,10),(2,'2024-01-18',4,11),(3,'2024-01-20',2,12),(4,'2024-01-25',6,13),(5,'2024-02-01',3,10),(6,'2024-02-05',13,14),(7,'2024-02-10',7,11),(8,'2024-02-15',5,12),(9,'2024-02-20',9,15),(10,'2024-02-25',8,10),(11,'2024-03-02',10,11),(12,'2024-03-08',14,12),(13,'2024-03-12',11,13),(14,'2024-03-18',1,14),(15,'2024-03-22',12,15);
/*!40000 ALTER TABLE `facturas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `insumos`
--

DROP TABLE IF EXISTS `insumos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `insumos` (
  `id_insumo` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `costo` decimal(10,2) DEFAULT NULL,
  `cantidad_utilizada` int DEFAULT NULL,
  `stock` int NOT NULL,
  PRIMARY KEY (`id_insumo`)
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `insumos`
--

LOCK TABLES `insumos` WRITE;
/*!40000 ALTER TABLE `insumos` DISABLE KEYS */;
INSERT INTO `insumos` VALUES (1,'Tijeras profesionales',85.50,1,3),(2,'Máquina de cortar',120.00,1,10),(3,'Peines surtidos',5.50,3,50),(4,'Cepillo redondo',12.75,2,30),(5,'Secador de cabello',95.00,1,8),(6,'Plancha de pelo',110.00,1,6),(7,'Rizador de cabello',85.00,1,1),(8,'Capas para tinte',8.50,5,40),(9,'Guantes desechables',3.20,10,200),(10,'Tinte de cabello',25.00,2,60),(11,'Decolorante',18.50,2,45),(12,'Shampoo profesional',15.00,5,35),(13,'Acondicionador',15.00,5,35),(14,'Cera para cabello',12.00,3,40),(15,'Gel fijador',8.50,4,0);
/*!40000 ALTER TABLE `insumos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `metodo_pago`
--

DROP TABLE IF EXISTS `metodo_pago`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `metodo_pago` (
  `id_pago` int NOT NULL AUTO_INCREMENT,
  `tipo_pago` varchar(50) DEFAULT NULL,
  `comision_pago` decimal(3,2) DEFAULT '0.00',
  `id_factura` int NOT NULL,
  PRIMARY KEY (`id_pago`),
  KEY `id_factura` (`id_factura`),
  CONSTRAINT `metodo_pago_ibfk_1` FOREIGN KEY (`id_factura`) REFERENCES `facturas` (`id_factura`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `metodo_pago`
--

LOCK TABLES `metodo_pago` WRITE;
/*!40000 ALTER TABLE `metodo_pago` DISABLE KEYS */;
INSERT INTO `metodo_pago` VALUES (1,'Efectivo',0.00,1),(2,'Tarjeta Crédito',3.50,2),(3,'Tarjeta Débito',2.00,3),(4,'Transferencia',1.50,4),(5,'Efectivo',0.00,5),(6,'Nequi',1.00,6),(7,'Daviplata',1.00,7),(8,'Tarjeta Crédito',3.50,8),(9,'Efectivo',0.00,9),(10,'Transferencia',1.50,10),(11,'PayPal',4.00,11),(12,'Efectivo',0.00,12),(13,'Tarjeta Débito',2.00,13),(14,'Nequi',1.00,14),(15,'Efectivo',0.00,15);
/*!40000 ALTER TABLE `metodo_pago` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `personas`
--

DROP TABLE IF EXISTS `personas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `personas` (
  `id_persona` int NOT NULL AUTO_INCREMENT,
  `nombre_persona` varchar(100) NOT NULL,
  `telefono` varchar(15) NOT NULL,
  `correo_electronico` varchar(100) DEFAULT NULL,
  `direccion` varchar(500) DEFAULT NULL,
  `id_rol` int DEFAULT NULL,
  PRIMARY KEY (`id_persona`),
  KEY `id_rol` (`id_rol`),
  CONSTRAINT `personas_ibfk_1` FOREIGN KEY (`id_rol`) REFERENCES `roles` (`id_rol`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `personas`
--

LOCK TABLES `personas` WRITE;
/*!40000 ALTER TABLE `personas` DISABLE KEYS */;
INSERT INTO `personas` VALUES (1,'Ana Rodríguez','3001234567','ana.rodriguez@peluqria.com','Calle 10 #5-30 Local 2 Bogotá',1),(2,'Carlos Méndez','3107654321','carlos.mendez@peluqria.com','Carrera 15 #8-20 Medellín',4),(3,'Laura Fernández','3209876543','laura.fernandez@peluqria.com','Avenida 7 #12-45 Cali',5),(4,'Jorge Ramírez','3154567890','jorge.ramirez@peluqria.com','Calle 20 #15-10 Barranquilla',6),(5,'María Torres','3012345678','maria.torres@peluqria.com','Carrera 8 #3-15 Cartagena',7),(6,'Pedro Sánchez','3223456789','pedro.sanchez@peluqria.com','Avenida 5 #18-30 Bucaramanga',8),(7,'Sofía Herrera','3134567890','sofia.herrera@peluqria.com','Calle 50 #25-40 Pereira',2),(8,'Diego Castro','3045678901','diego.castro@peluqria.com','Carrera 12 #7-60 Santa Marta',9),(9,'Valentina López','3167890123','valentina.lopez@gmail.com','Avenida 30 #40-50 Cúcuta',10),(10,'Andrés Gómez','3178901234','andres.gomez@gmail.com','Calle 100 #85-20 Ibagué',11),(11,'Camila Ruiz','3189012345','camila.ruiz@gmail.com','Carrera 25 #30-45 Manizales',12),(12,'Felipe Rojas','3190123456','felipe.rojas@hotmail.com','Avenida 18 #22-33 Neiva',12),(13,'Natalia Díaz','3501234567','natalia.diaz@gmail.com','Calle 75 #90-15 Villavicencio',10),(14,'Ricardo Mora','3512345678','ricardo.mora@hotmail.com','Carrera 5 #10-25 Pasto',3),(15,'Daniela Páez','3523456789','daniela.paez@gmail.com','Avenida 12 #45-60 Armenia',11);
/*!40000 ALTER TABLE `personas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `roles` (
  `id_rol` int NOT NULL AUTO_INCREMENT,
  `nombre_rol` varchar(50) NOT NULL,
  PRIMARY KEY (`id_rol`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `roles`
--

LOCK TABLES `roles` WRITE;
/*!40000 ALTER TABLE `roles` DISABLE KEYS */;
INSERT INTO `roles` VALUES (1,'Administrador'),(2,'Dueño'),(3,'Gerente'),(4,'Estilista Senior'),(5,'Estilista Junior'),(6,'Barbero Profesional'),(7,'Colorista'),(8,'Asistente'),(9,'Recepcionista'),(10,'Cliente Regular'),(11,'Cliente VIP'),(12,'Cliente Nuevo'),(13,'Aprendiz'),(14,'Maquillador'),(15,'Manicurista');
/*!40000 ALTER TABLE `roles` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `servicios`
--

DROP TABLE IF EXISTS `servicios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `servicios` (
  `id_servicio` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `precio` decimal(10,2) DEFAULT NULL,
  `comision_servicio` int DEFAULT '0',
  `id_insumo` int DEFAULT NULL,
  PRIMARY KEY (`id_servicio`),
  KEY `id_insumo` (`id_insumo`),
  CONSTRAINT `servicios_ibfk_1` FOREIGN KEY (`id_insumo`) REFERENCES `insumos` (`id_insumo`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `servicios`
--

LOCK TABLES `servicios` WRITE;
/*!40000 ALTER TABLE `servicios` DISABLE KEYS */;
INSERT INTO `servicios` VALUES (1,'Corte de cabello hombre',25.00,8,1),(2,'Corte de cabello mujer',35.00,10,1),(3,'Corte infantil',20.00,6,1),(4,'Afeitado clásico',18.00,5,2),(5,'Perfilado de barba',15.00,4,2),(6,'Tinte completo',80.00,20,10),(7,'Reflejos/mechas',90.00,22,11),(8,'Alisado',120.00,25,6),(9,'Peinado básico',25.00,8,4),(10,'Peinado de fiesta',50.00,15,5),(11,'Tratamiento capilar',45.00,12,12),(12,'Lavado y cepillado',15.00,5,13),(13,'Corte + Barba combo',38.00,12,1),(14,'Color fantasía',100.00,25,10),(15,'Cejas y depilación',20.00,6,8);
/*!40000 ALTER TABLE `servicios` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-05 19:41:09
