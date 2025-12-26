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
-- Table structure for table `patients`
--

DROP TABLE IF EXISTS `patients`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `patients` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `first_name` varchar(100) NOT NULL,
  `last_name` varchar(100) NOT NULL,
  `dob` date NOT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `blood_type` enum('A+','A-','B+','B-','AB+','AB-','O+','O-') DEFAULT NULL,
  `gender` enum('Male','Female') DEFAULT NULL,
  `allergies` text,
  `medications` text,
  `conditions` text,
  `immunizations` text,
  `emergency_contact` varchar(100) DEFAULT NULL,
  `visit_reason` text,
  `doctor_id` int(11) NOT NULL DEFAULT '0',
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
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `patients`
--

LOCK TABLES `patients` WRITE;
/*!40000 ALTER TABLE `patients` DISABLE KEYS */;
INSERT INTO `patients` VALUES (1,'jad','badr','2009-03-25',NULL,' ',NULL,'O+','Male',' ','wref',NULL,NULL,NULL,NULL,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,1),(2,'jad','badr','2025-03-25','76609555','jad@gmail.com','zahle','O+','Male','sfsdgf',NULL,NULL,NULL,'235344',NULL,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(3,'sfdgfds','dfshfdshs','2024-12-20','24355432','gsrthre','weryrewrte','B-','Female','wertew','reter','weryrttrgerwferyefrtertterhhefryhefryfhefy','trutetyytu','ertyrteurte','tryrtutyuyrttjyty',0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(4,'Olivia','Mhanna','2005-06-15','767676','olivia@gmail.com','beirut','B+','Female','b bb','Apo-propranolol',NULL,NULL,'097543','Check up',0,1,1,1,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,1,1),(5,'hfd','dgfh','2024-12-03','356536','gfdj','dfgjh',NULL,NULL,NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(6,'ngfhmfjg','dfjh','2024-12-20','536','dykhfuy','yukytk','A-','Female',NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(7,'ertdhe','rtyjrtyjty','2024-12-10','466','ytjyytu','','A-','Female',NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(8,'resg','rsthdh','2024-12-04','2435243','dgfhgdfj','gdfjfjg','A+','Female',NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(9,'tdrjrtyj','tryjrtyjrtj','2024-12-03','32456','dtjt','rjuuytjuy','A-','Female',NULL,NULL,NULL,NULL,NULL,NULL,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(10,'werg','rsger','2024-12-03','23423','etsgrt','rgsbdfh ','A-','Female',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,1,1,1,1,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(11,'srth','dryjdtj','2024-12-17','4321','sthr','eshhsthr','B+','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(12,'dgsh','gdss','2024-12-10','1244','rwge','wethr','AB+','Female',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(13,'sdfhgd','sfdgfds','2024-12-03','4534','dhgf','fgdhfd','B+','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(14,'sadfds','sadfg','2024-12-01','3423','shdffd','sdfhgfsh','AB+','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(15,'sgfdf','rgssf','2024-11-13','','','','A-','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(16,'eersherth','werhertnherht','2017-05-25','00000000','shwaqrwe','qwthgfnhdwt','B+','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(17,'sesjygff','sdfjhg,kty','2019-12-17','12346','wearsty','wert','AB+','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(18,'w5rj5ry','aewtfjktuyrewq','2024-10-09','1234567','poiuyrte','asdfghj','B-','Male',NULL,NULL,NULL,NULL,'234567890',NULL,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(19,'wersy',';liuyrte','2024-08-05','234576','k;ljhgftdrs','aesdgfhjkl;','A-','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(20,'asdgfhj','jk,hgfdsa','2024-09-02','124',';lkjhgfd','asdfghkj','A+','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(21,'dsfghjf','sfdghjgfdsa','2024-12-15','453768976','sfdghfds','adsfghfdsa','A-','Female',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(22,'adsfghh','hjgfdsa','2024-12-02','345678','adsfghtjkyu','lkjhgfd','A+','Male',NULL,NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(23,'Pia','M','2002-12-11','567890','Pia@gmail.com','Zahle','B+','Female','Spring Allergy','Panadol',NULL,NULL,'71345627','Severe stomach problem',1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),(24,'NBVC','B ','2018-11-29','767','F@gmail.com','ngcdr','AB-','Female',' v',NULL,NULL,NULL,NULL,NULL,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0);
/*!40000 ALTER TABLE `patients` ENABLE KEYS */;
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
