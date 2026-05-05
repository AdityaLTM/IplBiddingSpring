/*M!999999\- enable the sandbox mode */ 
-- MariaDB dump 10.19  Distrib 10.5.29-MariaDB, for debian-linux-gnu (x86_64)
--
-- Host: localhost    Database: appdb
-- ------------------------------------------------------
-- Server version	5.6.51

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `appdb`
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `appdb` /*!40100 DEFAULT CHARACTER SET latin1 */;

USE `appdb`;

--
-- Table structure for table `player`
--

DROP TABLE IF EXISTS `player`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `player` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `age` int(11) NOT NULL,
  `bidding_price` double NOT NULL,
  `category` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `sold` bit(1) NOT NULL,
  `team_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKdvd6ljes11r44igawmpm1mc5s` (`team_id`),
  CONSTRAINT `FKdvd6ljes11r44igawmpm1mc5s` FOREIGN KEY (`team_id`) REFERENCES `team` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=45 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `player`
--

LOCK TABLES `player` WRITE;
/*!40000 ALTER TABLE `player` DISABLE KEYS */;
INSERT INTO `player` VALUES (1,32,10000,'Batsman','Virat','\0',NULL),(2,32,10000,'Batsman','Virat','\0',NULL),(3,32,10000,'Batsman','Virat','\0',NULL),(4,32,10000,'Batsman','Virat','\0',NULL),(5,32,10000,'Batsman','Virat','\0',NULL),(6,32,10000,'Batsman','Virat','\0',NULL),(7,32,10000,'Batsman','Virat','\0',NULL),(8,32,10000,'Batsman','Virat','\0',NULL),(9,32,10000,'Batsman','Virat','\0',NULL),(10,32,10000,'Batsman','Virat','\0',NULL),(11,32,10000,'Batsman','Virat','\0',NULL),(12,32,10000,'Batsman','Virat','\0',NULL),(13,32,10000,'Batsman','Virat','\0',NULL),(14,32,10000,'Batsman','Virat','\0',NULL),(15,32,10000,'Batsman','Virat','\0',NULL),(16,32,10000,'Batsman','Virat','\0',NULL),(17,32,10000,'Batsman','Virat','\0',NULL),(18,32,10000,'Batsman','Virat','\0',NULL),(19,32,10000,'Batsman','Virat','\0',NULL),(20,32,10000,'Batsman','Virat','\0',NULL),(21,32,10000,'Batsman','Virat','\0',NULL),(22,32,10000,'Batsman','Virat','\0',NULL),(23,32,10000,'Batsman','Virat','\0',NULL),(24,32,10000,'Batsman','Virat','\0',NULL),(25,32,10000,'Batsman','Virat','\0',NULL),(26,32,10000,'Batsman','Virat','\0',NULL),(27,32,10000,'Batsman','Virat','\0',NULL),(28,32,10000,'Batsman','Virat','\0',NULL),(29,32,10000,'Batsman','Virat','\0',NULL),(30,32,10000,'Batsman','Virat','\0',NULL),(31,32,10000,'Batsman','Virat','\0',NULL),(32,32,10000,'Batsman','Virat','\0',NULL),(33,32,10000,'Batsman','Virat','\0',NULL),(34,32,10000,'Batsman','Virat','\0',NULL),(35,32,10000,'Batsman','Virat','\0',NULL),(36,32,10000,'Batsman','Virat','\0',NULL),(37,32,10000,'Batsman','Virat','\0',NULL),(38,32,10000,'Batsman','Virat','\0',NULL),(39,32,10000,'Batsman','Virat','\0',NULL),(40,32,10000,'Batsman','Virat','\0',NULL),(41,32,10000,'Batsman','Virat','\0',NULL),(42,32,10000,'Batsman','Virat','\0',NULL),(43,32,10000,'Batsman','Virat','\0',NULL),(44,32,10000,'Batsman','Virat','\0',NULL);
/*!40000 ALTER TABLE `player` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `team`
--

DROP TABLE IF EXISTS `team`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `team` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `maximum_budget` double NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=45 DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `team`
--

LOCK TABLES `team` WRITE;
/*!40000 ALTER TABLE `team` DISABLE KEYS */;
INSERT INTO `team` VALUES (1,45000,'RCB'),(2,45000,'RCB'),(3,45000,'RCB'),(4,45000,'RCB'),(5,45000,'RCB'),(6,45000,'RCB'),(7,45000,'RCB'),(8,45000,'RCB'),(9,45000,'RCB'),(10,45000,'RCB'),(11,45000,'RCB'),(12,45000,'RCB'),(13,45000,'RCB'),(14,45000,'RCB'),(15,45000,'RCB'),(16,45000,'RCB'),(17,45000,'RCB'),(18,45000,'RCB'),(19,45000,'RCB'),(20,45000,'RCB'),(21,45000,'RCB'),(22,45000,'RCB'),(23,45000,'RCB'),(24,45000,'RCB'),(25,45000,'RCB'),(26,45000,'RCB'),(27,45000,'RCB'),(28,45000,'RCB'),(29,45000,'RCB'),(30,45000,'RCB'),(31,45000,'RCB'),(32,45000,'RCB'),(33,45000,'RCB'),(34,45000,'RCB'),(35,45000,'RCB'),(36,45000,'RCB'),(37,45000,'RCB'),(38,45000,'RCB'),(39,45000,'RCB'),(40,45000,'RCB'),(41,45000,'RCB'),(42,45000,'RCB'),(43,45000,'RCB'),(44,45000,'RCB');
/*!40000 ALTER TABLE `team` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `user_id` bigint(20) NOT NULL,
  `password` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  `username` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-05 14:55:43
