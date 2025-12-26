-- MySQL dump 10.13  Distrib 8.0.15, for Win64 (x86_64)
--
-- Host: localhost    Database: oop2
-- ------------------------------------------------------
-- Server version	8.0.15

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
 SET NAMES utf8 ;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `vaccinationstatus`
--

DROP TABLE IF EXISTS `vaccinationstatus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `vaccinationstatus` (
  `PatientID` int(11) NOT NULL,
  `HepatitisB` tinyint(1) DEFAULT '0',
  `Penta_2Months` tinyint(1) DEFAULT '0',
  `PolioIM_2Months` tinyint(1) DEFAULT '0',
  `Rota_2Months` tinyint(1) DEFAULT '0',
  `Prevnar_2Months` tinyint(1) DEFAULT '0',
  `Penta_4Months` tinyint(1) DEFAULT '0',
  `PolioOral_4Months` tinyint(1) DEFAULT '0',
  `Rota_4Months` tinyint(1) DEFAULT '0',
  `Prevnar_4Months` tinyint(1) DEFAULT '0',
  `Penta_6Months` tinyint(1) DEFAULT '0',
  `PolioOral_6Months` tinyint(1) DEFAULT '0',
  `Rota_6Months` tinyint(1) DEFAULT '0',
  `Prevnar_6Months` tinyint(1) DEFAULT '0',
  `Measle_9Months` tinyint(1) DEFAULT '0',
  `MMR_1Year` tinyint(1) DEFAULT '0',
  `Varicella_1Year` tinyint(1) DEFAULT '0',
  `HepatitisA_1Year` tinyint(1) DEFAULT '0',
  `Prevnar_1Year` tinyint(1) DEFAULT '0',
  `Penta_1Year6Months` tinyint(1) DEFAULT '0',
  `Menectra_2Years` tinyint(1) DEFAULT '0',
  `Penta_4Years` tinyint(1) DEFAULT '0',
  `PolioOral_4Years` tinyint(1) DEFAULT '0',
  `MMR_4Years` tinyint(1) DEFAULT '0',
  `Varicella_4Years` tinyint(1) DEFAULT '0',
  `HPV` tinyint(1) DEFAULT '0',
  `Tdap` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`PatientID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `vaccinationstatus`
--

LOCK TABLES `vaccinationstatus` WRITE;
/*!40000 ALTER TABLE `vaccinationstatus` DISABLE KEYS */;
/*!40000 ALTER TABLE `vaccinationstatus` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-12-17 16:46:33
