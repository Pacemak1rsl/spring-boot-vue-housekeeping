mysqldump: [Warning] Using a password on the command line interface can be insecure.
-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: localhost    Database: xiaoyangtuo_o2o
-- ------------------------------------------------------
-- Server version	8.0.45

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin_user`
--

DROP TABLE IF EXISTS `admin_user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin_user` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `nickname` varchar(100) NOT NULL,
  `avatar` varchar(255) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'normal',
  `last_login_time` datetime DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_admin_user_username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin_user`
--

LOCK TABLES `admin_user` WRITE;
/*!40000 ALTER TABLE `admin_user` DISABLE KEYS */;
INSERT INTO `admin_user` VALUES (1,'admin','$2a$10$Ljs9Ut075Z7SrTNLVwHnmu5.Ojmg6xPWs3uY26a2BNs0A0vnJJFUe','系统管理员','https://images.unsplash.com/photo-1560250097-0b93528c311a?auto=format&fit=crop&w=240&q=80','13800000000','normal','2026-05-10 20:11:39','2026-04-01 08:00:00','2026-05-06 12:35:05',0),(2,'ops01','$2a$10$Sj2qNE0zFYUuXJeDy0qaBOfcguHt79xQMQ8Q2H/hkqAl61IHiZXTS','运营管理员','https://images.unsplash.com/photo-1557862921-37829c790f19?auto=format&fit=crop&w=240&q=80','13800000009','normal','2026-04-28 10:00:00','2026-04-10 08:00:00','2026-05-06 12:35:05',0);
/*!40000 ALTER TABLE `admin_user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `banner`
--

DROP TABLE IF EXISTS `banner`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `banner` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(120) NOT NULL,
  `image` varchar(255) NOT NULL,
  `link_url` varchar(255) DEFAULT NULL,
  `sort` int NOT NULL DEFAULT '0',
  `status` varchar(20) NOT NULL DEFAULT 'enabled',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_banner_status` (`status`),
  KEY `idx_banner_sort` (`sort`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `banner`
--

LOCK TABLES `banner` WRITE;
/*!40000 ALTER TABLE `banner` DISABLE KEYS */;
INSERT INTO `banner` VALUES (1,'一站式到家服务','https://images.unsplash.com/photo-1520607162513-77705c0f0d4a?auto=format&fit=crop&w=1400&q=80','/services',1,'enabled','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(2,'认证商家安心下单','https://images.unsplash.com/photo-1600880292203-757bb62b4baf?auto=format&fit=crop&w=1400&q=80','/shops',2,'enabled','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(3,'母婴陪护专场','https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b?auto=format&fit=crop&w=1400&q=80','/category/maternity',3,'disabled','2026-04-01 08:00:00','2026-04-01 08:00:00',0);
/*!40000 ALTER TABLE `banner` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chat_message`
--

DROP TABLE IF EXISTS `chat_message`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `chat_message` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL,
  `merchant_id` bigint NOT NULL,
  `shop_id` bigint NOT NULL,
  `from_role` varchar(20) NOT NULL,
  `content` varchar(1000) NOT NULL,
  `read_status` tinyint NOT NULL DEFAULT '0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_chat_message_user_id` (`user_id`),
  KEY `idx_chat_message_merchant_id` (`merchant_id`),
  KEY `idx_chat_message_shop_id` (`shop_id`)
) ENGINE=InnoDB AUTO_INCREMENT=108 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chat_message`
--

LOCK TABLES `chat_message` WRITE;
/*!40000 ALTER TABLE `chat_message` DISABLE KEYS */;
INSERT INTO `chat_message` VALUES (1,1,1,1,'merchant','您好，这里是暖屋家政服务中心，请问您想咨询哪类服务？',1,'2026-04-27 09:20:00','2026-04-27 09:20:00',0),(2,1,1,1,'user','想了解深度保洁今天下午是否可以上门。',1,'2026-04-27 09:21:00','2026-04-27 09:21:00',0),(3,1,1,1,'merchant','今天下午和明天上午都可以安排，您可以直接下单备注。',0,'2026-04-27 09:22:00','2026-04-27 09:22:00',0),(4,1,2,2,'merchant','我们支持空调、油烟机、冰箱和洗衣机的深度清洗。',1,'2026-04-27 10:10:00','2026-04-27 10:10:00',0),(5,1,2,2,'user','空调两台一起洗有没有优惠？',0,'2026-04-27 10:11:00','2026-04-27 10:11:00',0),(101,1,101,101,'merchant','您好，这里是小羊驼到家服务中心，请问您需要咨询哪类服务？',1,'2026-04-27 09:20:00','2026-04-27 09:20:00',0),(102,1,101,101,'user','想了解深度保洁今天下午是否可以上门。',1,'2026-04-27 09:21:00','2026-04-27 09:21:00',0),(103,1,101,101,'merchant','今天下午和明天上午都可以安排，您可以直接下单备注。',0,'2026-04-27 09:22:00','2026-04-27 09:22:00',0),(104,2,101,101,'user','请问月嫂服务支持岗前面谈吗？',0,'2026-04-28 08:12:00','2026-04-28 08:12:00',0),(105,2,101,101,'merchant','支持，我们会先安排顾问沟通需求，再约岗前面谈。',0,'2026-04-28 08:16:00','2026-04-28 08:16:00',0),(106,1,1,1,'user','现在最早什么时候可以上门？',0,'2026-05-10 19:24:43','2026-05-10 19:24:43',0),(107,1,1,1,'merchant','现在',0,'2026-05-10 19:24:57','2026-05-10 19:24:57',0);
/*!40000 ALTER TABLE `chat_message` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `coupon`
--

DROP TABLE IF EXISTS `coupon`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `coupon` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `creator_type` varchar(30) NOT NULL,
  `creator_id` bigint DEFAULT NULL,
  `name` varchar(100) NOT NULL,
  `amount` decimal(10,2) NOT NULL,
  `condition_amount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `apply_category` varchar(50) DEFAULT 'all',
  `apply_service_ids` varchar(255) DEFAULT NULL,
  `start_time` datetime NOT NULL,
  `end_time` datetime NOT NULL,
  `total_count` int NOT NULL DEFAULT '0',
  `received_count` int NOT NULL DEFAULT '0',
  `used_count` int NOT NULL DEFAULT '0',
  `status` varchar(20) NOT NULL DEFAULT 'enabled',
  `instruction` text,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_coupon_status` (`status`),
  KEY `idx_coupon_start_time` (`start_time`),
  KEY `idx_coupon_end_time` (`end_time`)
) ENGINE=InnoDB AUTO_INCREMENT=106 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `coupon`
--

LOCK TABLES `coupon` WRITE;
/*!40000 ALTER TABLE `coupon` DISABLE KEYS */;
INSERT INTO `coupon` VALUES (1,'platform',NULL,'平台新人满199减30',30.00,199.00,'all',NULL,'2026-04-01 00:00:00','2026-06-30 23:59:59',500,100,20,'enabled',NULL,'2026-04-01 10:00:00','2026-04-01 10:00:00',0),(2,'platform',NULL,'保洁服务立减25',25.00,129.00,'cleaning',NULL,'2026-04-01 00:00:00','2026-05-31 23:59:59',300,80,16,'enabled',NULL,'2026-04-01 10:00:00','2026-04-01 10:00:00',0),(3,'platform',NULL,'维修服务减20',20.00,120.00,'repair',NULL,'2026-04-01 00:00:00','2026-05-31 23:59:59',200,50,10,'enabled',NULL,'2026-04-01 10:00:00','2026-04-01 10:00:00',0),(4,'merchant',4,'月嫂护理减300',300.00,5000.00,'maternity',NULL,'2026-04-15 00:00:00','2026-07-15 23:59:59',60,18,5,'enabled',NULL,'2026-04-15 10:00:00','2026-04-15 10:00:00',0),(5,'merchant',1,'搬家安装组合减50',50.00,299.00,'moving',NULL,'2026-04-01 00:00:00','2026-06-15 23:59:59',120,40,12,'enabled',NULL,'2026-04-01 10:00:00','2026-04-01 10:00:00',0),(101,'merchant',101,'保洁立减券',30.00,199.00,'cleaning','101','2026-04-01 00:00:00','2026-05-31 23:59:59',500,318,176,'enabled',NULL,'2026-04-01 10:00:00','2026-04-01 10:00:00',0),(102,'merchant',101,'维修应急券',20.00,120.00,'repair','103,106','2026-04-10 00:00:00','2026-05-20 23:59:59',300,205,126,'enabled',NULL,'2026-04-10 10:00:00','2026-04-10 10:00:00',0),(103,'merchant',101,'空调清洗体验券',25.00,199.00,'appliance_cleaning','102','2026-04-01 00:00:00','2026-04-30 23:59:59',200,188,142,'expired',NULL,'2026-04-01 10:00:00','2026-04-01 10:00:00',0),(104,'merchant',101,'长周期护理券',300.00,5000.00,'maternity','105,108','2026-04-15 00:00:00','2026-06-30 23:59:59',100,42,14,'enabled',NULL,'2026-04-15 10:00:00','2026-04-15 10:00:00',0),(105,'merchant',101,'安装焕新券',15.00,150.00,'installation','107','2026-04-20 00:00:00','2026-06-20 23:59:59',260,61,13,'disabled',NULL,'2026-04-20 10:00:00','2026-04-20 10:00:00',0);
/*!40000 ALTER TABLE `coupon` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `finance_record`
--

DROP TABLE IF EXISTS `finance_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `finance_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_id` bigint NOT NULL,
  `order_no` varchar(50) NOT NULL,
  `user_id` bigint NOT NULL,
  `merchant_id` bigint NOT NULL,
  `shop_id` bigint NOT NULL,
  `service_name` varchar(100) NOT NULL,
  `pay_amount` decimal(10,2) NOT NULL,
  `coupon_amount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `platform_discount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `actual_amount` decimal(10,2) NOT NULL,
  `platform_fee` decimal(10,2) NOT NULL DEFAULT '0.00',
  `merchant_amount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `pay_type` varchar(30) NOT NULL,
  `finance_type` varchar(30) NOT NULL,
  `status` varchar(20) NOT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `finance_record`
--

LOCK TABLES `finance_record` WRITE;
/*!40000 ALTER TABLE `finance_record` DISABLE KEYS */;
INSERT INTO `finance_record` VALUES (1,2,'YD202604260002',1,2,2,'空调家电深度清洗',159.00,30.00,0.00,159.00,15.90,143.10,'wechat','payment','success','2026-04-26 18:35:00','2026-04-26 18:35:00',0),(2,3,'YD202604250003',1,3,3,'水电上门维修',158.00,0.00,0.00,158.00,15.80,142.20,'alipay','payment','success','2026-04-25 09:10:00','2026-04-25 09:10:00',0),(3,4,'YD202604240004',1,4,4,'老人日常陪护',268.00,0.00,0.00,268.00,26.80,241.20,'balance','payment','success','2026-04-24 20:05:00','2026-04-24 20:05:00',0),(4,5,'YD202604200005',1,1,1,'同城搬家服务',339.00,50.00,10.00,339.00,33.90,305.10,'wechat','payment','success','2026-04-19 18:10:00','2026-04-19 18:10:00',0),(5,6,'YD202604180006',1,4,4,'月嫂育儿护理',12800.00,0.00,0.00,12800.00,1280.00,11520.00,'mock','payment','success','2026-04-17 10:05:00','2026-04-17 10:05:00',0),(6,7,'YD202604150007',1,1,1,'家庭深度保洁',104.00,25.00,0.00,104.00,10.40,93.60,'wechat','payment','success','2026-04-14 19:05:00','2026-04-14 19:05:00',0),(7,8,'YD202604140008',1,2,2,'空调家电深度清洗',189.00,0.00,0.00,189.00,18.90,170.10,'alipay','payment','success','2026-04-13 18:05:00','2026-04-13 18:05:00',0),(8,9,'YD202604130009',1,3,3,'水电上门维修',138.00,20.00,0.00,138.00,13.80,124.20,'wechat','payment','success','2026-04-12 19:05:00','2026-04-12 19:05:00',0),(9,10,'YD202604120010',1,4,4,'老人日常陪护',268.00,0.00,0.00,268.00,26.80,241.20,'balance','payment','success','2026-04-11 20:03:00','2026-04-11 20:03:00',0),(10,109,'YD202605061238497001',1,1,1,'家庭深度保洁',104.00,25.00,0.00,104.00,10.40,93.60,'wechat','payment','success','2026-05-06 12:38:53','2026-05-06 12:38:53',0),(11,1,'YD202604270001',1,1,1,'家庭深度保洁',129.00,0.00,0.00,129.00,12.90,116.10,'wechat','payment','success','2026-05-06 12:39:37','2026-05-06 12:39:37',0);
/*!40000 ALTER TABLE `finance_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `merchant`
--

DROP TABLE IF EXISTS `merchant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `merchant` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `account` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `merchant_name` varchar(100) NOT NULL,
  `contact_name` varchar(50) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `avatar` varchar(255) DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'normal',
  `audit_status` varchar(20) NOT NULL DEFAULT 'approved',
  `last_login_time` datetime DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=102 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `merchant`
--

LOCK TABLES `merchant` WRITE;
/*!40000 ALTER TABLE `merchant` DISABLE KEYS */;
INSERT INTO `merchant` VALUES (1,'merchant01','$2a$10$NMEo1uQxzw.NMc3u/Z39F.yqLam4Pfw6tKJeRTg1CtZWZAc7MACeC','暖屋家政服务中心','陈经理','13900000011','https://images.unsplash.com/photo-1573497019940-1c28c88b4f3e?auto=format&fit=crop&w=240&q=80','normal','approved','2026-05-10 19:24:33','2026-03-01 10:00:00','2026-05-06 12:35:04',0),(2,'merchant02','$2a$10$8ARlQkh7S/W8WqF8kbDKruk6ZVCnhj6PxTt.gnorQQ1XDnF7kBmbe','蓝鲸家电养护','刘经理','13900000012','https://images.unsplash.com/photo-1560250097-0b93528c311a?auto=format&fit=crop&w=240&q=80','normal','approved',NULL,'2026-03-02 10:00:00','2026-05-06 12:35:04',0),(3,'merchant03','$2a$10$6YQv5SqDMb.D11ZWA01eMuY2F0xbH/aeMOW.WLaSBADdIPX5kU3qe','安心快修服务站','黄师傅','13900000013','https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=240&q=80','normal','approved',NULL,'2026-03-03 10:00:00','2026-05-06 12:35:04',0),(4,'merchant04','$2a$10$sVj7TKbrDfMucY0/Mm8HaOcDp2WCPzXg0pSbKAQ3EaXoQM6EWhlXu','星愿陪护中心','张店长','13900000014','https://images.unsplash.com/photo-1544005313-94ddf0286df2?auto=format&fit=crop&w=240&q=80','normal','approved',NULL,'2026-03-04 10:00:00','2026-05-06 12:35:04',0),(101,'merchant001','$2a$10$6kN1kKSXaO1MXbILhQ6GPeR8eLgPeJQtGeKAZ5nLL.gVqQsbVon/m','小羊驼到家服务中心','王先生','13800000002','https://images.unsplash.com/photo-1556157382-97eda2d62296?auto=format&fit=crop&w=240&q=80','normal','approved','2026-04-27 09:00:00','2026-04-01 09:00:00','2026-05-06 12:35:04',0);
/*!40000 ALTER TABLE `merchant` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `merchant_apply`
--

DROP TABLE IF EXISTS `merchant_apply`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `merchant_apply` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `account` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `shop_name` varchar(100) NOT NULL,
  `contact_name` varchar(50) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `main_services` varchar(255) DEFAULT NULL,
  `shop_address` varchar(255) DEFAULT NULL,
  `service_area` varchar(255) DEFAULT NULL,
  `business_hours` varchar(100) DEFAULT NULL,
  `description` text,
  `license_image` varchar(255) DEFAULT NULL,
  `id_card_image` varchar(255) DEFAULT NULL,
  `cover_image` varchar(255) DEFAULT NULL,
  `apply_status` varchar(20) NOT NULL DEFAULT 'pending',
  `reject_reason` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_merchant_apply_account` (`account`),
  KEY `idx_merchant_apply_status` (`apply_status`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `merchant_apply`
--

LOCK TABLES `merchant_apply` WRITE;
/*!40000 ALTER TABLE `merchant_apply` DISABLE KEYS */;
INSERT INTO `merchant_apply` VALUES (1,'merchant-pending','$2a$10$Gk6qLz2qRR9S1n5Ps3RtLOQe1gJzAfPHfgu3a1uAmxW4dj9KKvNd.','待审核家政服务站','李申请','13800000022','家政保洁,家电清洗','广州市番禺区大学城外环西路 200 号','番禺区、海珠区','08:00-21:00','用于商家端入驻申请状态演示。','https://images.unsplash.com/photo-1450101499163-c8848c66ca85?auto=format&fit=crop&w=900&q=80','https://images.unsplash.com/photo-1554224155-6726b3ff858f?auto=format&fit=crop&w=900&q=80','https://images.unsplash.com/photo-1520607162513-77705c0f0d4a?auto=format&fit=crop&w=1200&q=80','pending',NULL,'2026-04-25 10:00:00','2026-05-06 12:35:05',0),(2,'merchant-rejected','$2a$10$Hcu4aYUPatcACo60ZICn/eiFsq8Egk7SDWbtZ3Vi3hbUW4UObHc0K','被驳回的服务站','周申请','13800000023','老人陪护','广州市天河区体育西路 66 号','天河区','09:00-18:00','用于驳回状态演示。','https://images.unsplash.com/photo-1450101499163-c8848c66ca85?auto=format&fit=crop&w=900&q=80','https://images.unsplash.com/photo-1554224155-6726b3ff858f?auto=format&fit=crop&w=900&q=80','https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b?auto=format&fit=crop&w=1200&q=80','rejected','资质材料不完整，请补充营业执照高清照片。','2026-04-20 09:00:00','2026-05-06 12:35:05',0),(3,'merchant_codex_54046','$2a$10$EeTKOrp.6Lq6pO9PT0OI6urEQaNy9ArMq2I7sRD9k/SfDboeLjMzi','Codex?????','?????','13768989707','????','???????????? 1 ?','???','09:00-18:00','????????','/uploads/test-license.png','/uploads/test-id.png','/uploads/test-cover.png','pending',NULL,'2026-05-09 21:25:06','2026-05-09 21:25:06',0);
/*!40000 ALTER TABLE `merchant_apply` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notice`
--

DROP TABLE IF EXISTS `notice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notice` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(120) NOT NULL,
  `content` text NOT NULL,
  `position` varchar(20) NOT NULL DEFAULT 'all',
  `status` varchar(20) NOT NULL DEFAULT 'enabled',
  `publish_time` datetime DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_notice_position` (`position`),
  KEY `idx_notice_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notice`
--

LOCK TABLES `notice` WRITE;
/*!40000 ALTER TABLE `notice` DISABLE KEYS */;
INSERT INTO `notice` VALUES (1,'五一服务高峰提醒','请商家提前安排节假日排班，确保订单及时处理。','merchant','enabled','2026-04-26 10:00:00','2026-04-26 10:00:00','2026-04-26 10:00:00',0),(2,'平台保洁焕新活动上线','平台满减活动已开启，用户端首页同步展示。','all','enabled','2026-04-25 12:30:00','2026-04-25 12:30:00','2026-04-25 12:30:00',0),(3,'用户端隐私政策更新通知','隐私政策已更新，请相关用户和商家注意查看。','user','disabled','2026-04-18 09:00:00','2026-04-18 09:00:00','2026-04-18 09:00:00',0);
/*!40000 ALTER TABLE `notice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `operation_log`
--

DROP TABLE IF EXISTS `operation_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `operation_log` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `operator_id` bigint NOT NULL,
  `operator_role` varchar(20) NOT NULL,
  `operator_name` varchar(100) NOT NULL,
  `module` varchar(50) NOT NULL,
  `operation` varchar(50) NOT NULL,
  `content` varchar(500) DEFAULT NULL,
  `ip` varchar(64) DEFAULT NULL,
  `result` varchar(20) NOT NULL DEFAULT 'success',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_operation_log_operator_id` (`operator_id`),
  KEY `idx_operation_log_module` (`module`),
  KEY `idx_operation_log_operation` (`operation`),
  KEY `idx_operation_log_create_time` (`create_time`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `operation_log`
--

LOCK TABLES `operation_log` WRITE;
/*!40000 ALTER TABLE `operation_log` DISABLE KEYS */;
INSERT INTO `operation_log` VALUES (1,1,'ADMIN','admin','登录','管理员登录','管理员登录后台','127.0.0.1','success','2026-04-26 09:00:00'),(2,1,'ADMIN','admin','商家审核','审核通过','审核通过 蓝鲸家电清洗','127.0.0.1','success','2026-04-25 16:10:00'),(3,1,'ADMIN','admin','服务审核','审核驳回','驳回 管道快速疏通','127.0.0.1','success','2026-04-24 18:20:00'),(4,1,'ADMIN','admin','用户管理','禁用用户','禁用用户 体验用户','127.0.0.1','success','2026-04-23 14:00:00'),(5,1,'ADMIN','admin','系统配置','更新配置','更新订单自动取消时间','127.0.0.1','success','2026-04-22 09:40:00'),(6,1,'ADMIN','系统管理员','管理员认证','登录','管理员登录后台','127.0.0.1','success','2026-05-10 20:11:39');
/*!40000 ALTER TABLE `operation_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `order_option`
--

DROP TABLE IF EXISTS `order_option`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `order_option` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_id` bigint NOT NULL,
  `option_key` varchar(50) NOT NULL,
  `option_label` varchar(100) NOT NULL,
  `option_value` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=115 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `order_option`
--

LOCK TABLES `order_option` WRITE;
/*!40000 ALTER TABLE `order_option` DISABLE KEYS */;
INSERT INTO `order_option` VALUES (1,1,'clean_type','清洁类型','深度保洁','2026-04-27 08:30:00','2026-04-27 08:30:00',0),(2,1,'house_area','房屋面积','60-100㎡','2026-04-27 08:30:00','2026-04-27 08:30:00',0),(3,2,'appliance_type','家电类型','空调','2026-04-26 18:30:00','2026-04-26 18:30:00',0),(4,2,'quantity','清洗数量','2台','2026-04-26 18:30:00','2026-04-26 18:30:00',0),(5,3,'repair_type','维修类型','灯具维修','2026-04-25 09:00:00','2026-04-25 09:00:00',0),(6,3,'fault_desc','故障描述','厨房灯具频繁闪烁','2026-04-25 09:00:00','2026-04-25 09:00:00',0),(7,4,'care_type','陪护类型','陪诊服务','2026-04-24 20:00:00','2026-04-24 20:00:00',0),(8,4,'care_duration','服务时长','全天','2026-04-24 20:00:00','2026-04-24 20:00:00',0),(9,5,'moving_type','搬家类型','两居室','2026-04-19 18:00:00','2026-04-19 18:00:00',0),(10,5,'has_elevator','是否有电梯','有','2026-04-19 18:00:00','2026-04-19 18:00:00',0),(11,6,'service_type','服务类型','住家月嫂','2026-04-17 10:00:00','2026-04-17 10:00:00',0),(12,6,'service_cycle','服务周期','26天','2026-04-17 10:00:00','2026-04-17 10:00:00',0),(13,7,'clean_type','清洁类型','日常保洁','2026-04-14 19:00:00','2026-04-14 19:00:00',0),(14,7,'need_kitchen','是否厨房深清','是','2026-04-14 19:00:00','2026-04-14 19:00:00',0),(15,8,'appliance_type','家电类型','空调','2026-04-13 18:00:00','2026-04-13 18:00:00',0),(16,8,'need_disassembly','是否拆机清洗','是','2026-04-13 18:00:00','2026-04-13 18:00:00',0),(17,9,'repair_type','维修类型','电路检修','2026-04-12 19:00:00','2026-04-12 19:00:00',0),(18,10,'need_cooking','是否做饭','否','2026-04-11 20:00:00','2026-04-11 20:00:00',0),(101,101,'applianceType','家电类型','空调','2026-04-26 10:20:00','2026-04-26 10:20:00',0),(102,101,'cleanCount','清洗数量','2台','2026-04-26 10:20:00','2026-04-26 10:20:00',0),(103,102,'repairType','维修类型','水电维修','2026-04-26 08:30:00','2026-04-26 08:30:00',0),(104,102,'faultDesc','故障描述','厨房插座跳闸','2026-04-26 08:30:00','2026-04-26 08:30:00',0),(105,103,'cleanType','清洁类型','深度保洁','2026-04-25 18:40:00','2026-04-25 18:40:00',0),(106,103,'houseArea','房屋面积','60-100平','2026-04-25 18:40:00','2026-04-25 18:40:00',0),(107,104,'careType','陪护类型','陪同就医','2026-04-24 20:00:00','2026-04-24 20:00:00',0),(108,104,'serviceDuration','服务时长','全天','2026-04-24 20:00:00','2026-04-24 20:00:00',0),(109,108,'installationType','安装类型','家具','2026-04-20 15:35:00','2026-04-20 15:35:00',0),(110,108,'installCount','安装数量','3件','2026-04-20 15:35:00','2026-04-20 15:35:00',0),(111,109,'cleanType','清洁类型','日常保洁','2026-05-06 12:38:49','2026-05-06 12:38:49',0),(112,109,'houseArea','房屋面积','60-100㎡','2026-05-06 12:38:49','2026-05-06 12:38:49',0),(113,109,'needGlass','是否需要擦玻璃','是','2026-05-06 12:38:49','2026-05-06 12:38:49',0),(114,109,'needKitchen','是否需要厨房深度清洁','是','2026-05-06 12:38:49','2026-05-06 12:38:49',0);
/*!40000 ALTER TABLE `order_option` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_no` varchar(50) NOT NULL,
  `user_id` bigint NOT NULL,
  `merchant_id` bigint NOT NULL,
  `shop_id` bigint NOT NULL,
  `service_id` bigint NOT NULL,
  `service_name` varchar(100) NOT NULL,
  `service_image` varchar(255) DEFAULT NULL,
  `service_category` varchar(50) NOT NULL,
  `user_name` varchar(50) NOT NULL,
  `user_phone` varchar(20) NOT NULL,
  `service_address` varchar(255) NOT NULL,
  `longitude` decimal(10,6) DEFAULT NULL,
  `latitude` decimal(10,6) DEFAULT NULL,
  `appointment_time` datetime NOT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `amount` decimal(10,2) NOT NULL,
  `coupon_amount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `platform_discount` decimal(10,2) NOT NULL DEFAULT '0.00',
  `user_coupon_id` bigint DEFAULT NULL,
  `pay_amount` decimal(10,2) NOT NULL,
  `pay_type` varchar(30) DEFAULT NULL,
  `pay_status` varchar(30) NOT NULL DEFAULT 'unpaid',
  `order_status` varchar(30) NOT NULL DEFAULT 'pending_payment',
  `abnormal` tinyint NOT NULL DEFAULT '0',
  `abnormal_remark` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `pay_time` datetime DEFAULT NULL,
  `accept_time` datetime DEFAULT NULL,
  `finish_time` datetime DEFAULT NULL,
  `cancel_time` datetime DEFAULT NULL,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_orders_order_no` (`order_no`),
  KEY `idx_orders_user_id` (`user_id`),
  KEY `idx_orders_merchant_id` (`merchant_id`),
  KEY `idx_orders_shop_id` (`shop_id`),
  KEY `idx_orders_service_id` (`service_id`),
  KEY `idx_orders_order_status` (`order_status`),
  KEY `idx_orders_pay_status` (`pay_status`),
  KEY `idx_orders_create_time` (`create_time`)
) ENGINE=InnoDB AUTO_INCREMENT=110 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (1,'YD202604270001',1,1,1,1,'家庭深度保洁','https://images.pexels.com/photos/6223039/pexels-photo-6223039.jpeg?auto=compress&cs=tinysrgb&w=960','cleaning','小羊驼同学','13800000001','广东省广州市番禺区 大学城外环西路 100 号 A 栋 601',113.392400,23.057100,'2026-05-01 09:00:00','请自带除螨设备',129.00,0.00,0.00,NULL,129.00,'wechat','paid','reviewed',0,NULL,'2026-04-27 08:30:00','2026-05-06 12:39:38','2026-05-06 12:39:40','2026-05-06 12:39:41',NULL,'2026-05-06 12:39:45',0),(2,'YD202604260002',1,2,2,2,'空调家电深度清洗','https://images.pexels.com/photos/9462298/pexels-photo-9462298.jpeg?auto=compress&cs=tinysrgb&w=960','appliance_cleaning','小羊驼同学','13800000001','广东省广州市天河区 珠江新城花城大道 66 号 2 栋 1002',113.324500,23.123300,'2026-04-28 14:00:00','',189.00,30.00,0.00,1,159.00,'wechat','paid','pending_accept',0,NULL,'2026-04-26 18:30:00','2026-04-26 18:35:00',NULL,NULL,NULL,'2026-04-26 18:35:00',0),(3,'YD202604250003',1,3,3,3,'水电上门维修','https://images.pexels.com/photos/5463585/pexels-photo-5463585.jpeg?auto=compress&cs=tinysrgb&w=960','repair','小羊驼同学','13800000001','广东省广州市天河区 珠江新城花城大道 66 号 2 栋 1002',113.324500,23.123300,'2026-04-27 10:00:00','厨房灯具频繁闪烁',158.00,0.00,0.00,NULL,158.00,'alipay','paid','in_service',0,NULL,'2026-04-25 09:00:00','2026-04-25 09:10:00','2026-04-25 09:30:00',NULL,NULL,'2026-04-25 09:30:00',0),(4,'YD202604240004',1,4,4,8,'老人日常陪护','https://images.pexels.com/photos/29372693/pexels-photo-29372693.jpeg?auto=compress&cs=tinysrgb&w=960','elderly_care','小羊驼同学','13800000001','广东省广州市番禺区 大学城外环西路 100 号 A 栋 601',113.392400,23.057100,'2026-04-26 08:00:00','需要协助陪同医院复查',268.00,0.00,0.00,NULL,268.00,'balance','paid','pending_review',0,NULL,'2026-04-24 20:00:00','2026-04-24 20:05:00','2026-04-25 07:50:00','2026-04-25 18:10:00',NULL,'2026-04-25 18:10:00',0),(5,'YD202604200005',1,1,1,4,'同城搬家服务','https://images.unsplash.com/photo-1600880292203-757bb62b4baf?auto=format&fit=crop&w=960&q=80','moving','小羊驼同学','13800000001','广东省广州市番禺区 大学城外环西路 100 号 A 栋 601',113.392400,23.057100,'2026-04-20 09:00:00','两居室搬运',399.00,50.00,10.00,4,339.00,'wechat','paid','reviewed',0,NULL,'2026-04-19 18:00:00','2026-04-19 18:10:00','2026-04-20 08:00:00','2026-04-20 14:00:00',NULL,'2026-04-20 14:10:00',0),(6,'YD202604180006',1,4,4,5,'月嫂育儿护理','https://images.unsplash.com/photo-1516627145497-ae6968895b74?auto=format&fit=crop&w=960&q=80','maternity','小羊驼同学','13800000001','广东省广州市天河区 珠江新城花城大道 66 号 2 栋 1002',113.324500,23.123300,'2026-04-18 08:00:00','需要住家月嫂',12800.00,0.00,0.00,NULL,12800.00,'mock','paid','reviewed',0,NULL,'2026-04-17 10:00:00','2026-04-17 10:05:00','2026-04-18 08:00:00','2026-04-18 18:00:00',NULL,'2026-04-18 18:00:00',0),(7,'YD202604150007',1,1,1,1,'家庭深度保洁','https://images.pexels.com/photos/6223039/pexels-photo-6223039.jpeg?auto=compress&cs=tinysrgb&w=960','cleaning','小羊驼同学','13800000001','广东省广州市番禺区 大学城外环西路 100 号 A 栋 601',113.392400,23.057100,'2026-04-15 09:00:00','重点清理厨房和卫生间',129.00,25.00,0.00,2,104.00,'wechat','paid','reviewed',0,NULL,'2026-04-14 19:00:00','2026-04-14 19:05:00','2026-04-15 08:50:00','2026-04-15 11:10:00',NULL,'2026-04-15 11:20:00',0),(8,'YD202604140008',1,2,2,2,'空调家电深度清洗','https://images.pexels.com/photos/9462298/pexels-photo-9462298.jpeg?auto=compress&cs=tinysrgb&w=960','appliance_cleaning','小羊驼同学','13800000001','广东省广州市天河区 珠江新城花城大道 66 号 2 栋 1002',113.324500,23.123300,'2026-04-14 14:00:00','两台空调一起清洗',189.00,0.00,0.00,NULL,189.00,'alipay','paid','reviewed',0,NULL,'2026-04-13 18:00:00','2026-04-13 18:05:00','2026-04-14 13:40:00','2026-04-14 15:20:00',NULL,'2026-04-14 15:30:00',0),(9,'YD202604130009',1,3,3,3,'水电上门维修','https://images.pexels.com/photos/5463585/pexels-photo-5463585.jpeg?auto=compress&cs=tinysrgb&w=960','repair','小羊驼同学','13800000001','广东省广州市天河区 珠江新城花城大道 66 号 2 栋 1002',113.324500,23.123300,'2026-04-13 09:30:00','插座接触不良',158.00,20.00,0.00,5,138.00,'wechat','paid','reviewed',0,NULL,'2026-04-12 19:00:00','2026-04-12 19:05:00','2026-04-13 09:10:00','2026-04-13 10:00:00',NULL,'2026-04-13 10:05:00',0),(10,'YD202604120010',1,4,4,8,'老人日常陪护','https://images.pexels.com/photos/29372693/pexels-photo-29372693.jpeg?auto=compress&cs=tinysrgb&w=960','elderly_care','小羊驼同学','13800000001','广东省广州市番禺区 大学城外环西路 100 号 A 栋 601',113.392400,23.057100,'2026-04-12 08:00:00','半天陪护，陪同散步',268.00,0.00,0.00,NULL,268.00,'balance','paid','reviewed',0,NULL,'2026-04-11 20:00:00','2026-04-11 20:03:00','2026-04-12 07:50:00','2026-04-12 13:10:00',NULL,'2026-04-12 13:20:00',0),(101,'MO202604260001',1,101,101,102,'小羊驼空调深度清洗','https://images.pexels.com/photos/5463582/pexels-photo-5463582.jpeg?auto=compress&cs=tinysrgb&w=960','家电清洗','张三','13800000001','广州市海珠区江南大道中 88 号 18 楼 1802',113.277800,23.093300,'2026-04-27 14:00:00','两台挂机，下午有人在家。',219.00,20.00,0.00,NULL,199.00,'wechat','paid','pending_accept',0,NULL,'2026-04-26 10:20:00','2026-04-26 10:22:00',NULL,NULL,NULL,'2026-04-26 10:22:00',0),(102,'MO202604260002',2,101,101,103,'小羊驼家庭水电维修','https://images.pexels.com/photos/5691589/pexels-photo-5691589.jpeg?cs=srgb&dl=pexels-kseniachernaya-5691589.jpg&fm=jpg','上门维修','李四','13800000002','广州市天河区花城大道 66 号 1002',113.324500,23.123300,'2026-04-27 09:00:00','厨房插座跳闸，请尽快处理。',168.00,0.00,0.00,NULL,168.00,'alipay','paid','in_service',0,NULL,'2026-04-26 08:30:00','2026-04-26 08:33:00','2026-04-26 08:50:00',NULL,NULL,'2026-04-26 08:50:00',0),(103,'MO202604250003',1,101,101,101,'小羊驼深度保洁套餐','https://images.pexels.com/photos/7641496/pexels-photo-7641496.jpeg?auto=compress&cs=tinysrgb&w=960','家政保洁','张三','13800000001','广州市番禺区大学城外环西路 100 号 A 栋 601',113.392400,23.057100,'2026-04-26 09:00:00','重点清洁厨房与卫生间。',188.00,30.00,0.00,NULL,158.00,'wechat','paid','pending_review',0,NULL,'2026-04-25 18:40:00','2026-04-25 18:42:00','2026-04-25 19:00:00','2026-04-26 12:15:00',NULL,'2026-04-26 12:15:00',0),(104,'MO202604240004',1,101,101,108,'小羊驼老人白天陪护','https://images.unsplash.com/photo-1576765608622-067973a79f53?auto=format&fit=crop&w=960&q=80','老人陪护','张三','13800000001','广州市越秀区东风中路 126 号 903',113.264385,23.129112,'2026-04-25 08:00:00','需要陪同去医院复查。',268.00,0.00,0.00,NULL,268.00,'balance','paid','reviewed',0,NULL,'2026-04-24 20:00:00','2026-04-24 20:03:00','2026-04-24 20:20:00','2026-04-25 18:10:00',NULL,'2026-04-25 18:10:00',0),(105,'MO202604230005',1,101,101,104,'小羊驼同城搬家服务','https://images.unsplash.com/photo-1600518464441-9154a4dea21b?auto=format&fit=crop&w=960&q=80','搬家服务','张三','13800000001','广州市白云区机场路 378 号 1104',113.255200,23.170200,'2026-04-24 13:00:00','有部分书架需要拆装。',499.00,50.00,0.00,NULL,449.00,'wechat','paid','canceled',0,NULL,'2026-04-23 16:20:00','2026-04-23 16:22:00',NULL,NULL,'2026-04-23 18:00:00','2026-04-23 18:00:00',0),(106,'MO202604220006',2,101,101,105,'小羊驼月嫂 26 天住家护理','https://images.pexels.com/photos/7282479/pexels-photo-7282479.jpeg?auto=compress&cs=tinysrgb&w=960','月嫂育儿','李四','13800000002','广州市天河区体育东路 188 号 21 楼',113.329100,23.132900,'2026-05-03 09:00:00','预产期在 5 月上旬。',12800.00,300.00,0.00,NULL,12500.00,'bank','refunding','refunding',0,NULL,'2026-04-22 11:00:00','2026-04-22 11:05:00','2026-04-22 13:20:00',NULL,NULL,'2026-04-22 13:20:00',0),(107,'MO202604210007',1,101,101,106,'小羊驼管道快速疏通','https://images.unsplash.com/photo-1585704032915-c3400ca199e7?auto=format&fit=crop&w=960&q=80','管道疏通','张三','13800000001','广州市海珠区南洲路 19 号 802',113.301000,23.084500,'2026-04-21 20:00:00','厨房下水非常慢。',158.00,0.00,0.00,NULL,158.00,'alipay','refunded','refunded',0,NULL,'2026-04-21 18:12:00','2026-04-21 18:13:00','2026-04-21 18:30:00',NULL,NULL,'2026-04-21 18:30:00',0),(108,'MO202604200008',2,101,101,107,'小羊驼家具灯具安装','https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=960&q=80','家具安装','李四','13800000002','广州市番禺区市桥街清河东路 66 号 1201',113.361200,22.948500,'2026-04-28 10:00:00','需要安装两组书柜和一个吊灯。',208.00,10.00,0.00,NULL,198.00,'wechat','paid','pending_accept',0,NULL,'2026-04-20 15:35:00','2026-04-20 15:38:00',NULL,NULL,NULL,'2026-04-20 15:38:00',0),(109,'YD202605061238497001',1,1,1,1,'家庭深度保洁','https://images.pexels.com/photos/6223039/pexels-photo-6223039.jpeg?auto=compress&cs=tinysrgb&w=960','cleaning','小羊驼同学','13800000001','广东省江门市蓬江区环市街道广场西路五邑华侨广场',113.083576,22.613683,'2026-05-01 11:00:00','',129.00,25.00,0.00,2,104.00,'wechat','paid','reviewed',0,NULL,'2026-05-06 12:38:49','2026-05-06 12:38:53','2026-05-06 12:39:11','2026-05-06 12:39:13',NULL,'2026-05-06 12:39:17',0);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payment_record`
--

DROP TABLE IF EXISTS `payment_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_id` bigint NOT NULL,
  `order_no` varchar(50) NOT NULL,
  `user_id` bigint NOT NULL,
  `merchant_id` bigint NOT NULL,
  `pay_no` varchar(50) NOT NULL,
  `pay_type` varchar(30) NOT NULL,
  `pay_amount` decimal(10,2) NOT NULL,
  `pay_status` varchar(30) NOT NULL,
  `transaction_id` varchar(100) DEFAULT NULL,
  `pay_time` datetime DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payment_record`
--

LOCK TABLES `payment_record` WRITE;
/*!40000 ALTER TABLE `payment_record` DISABLE KEYS */;
INSERT INTO `payment_record` VALUES (1,2,'YD202604260002',1,2,'PAY2026042618351001','wechat',159.00,'paid','MOCK-WX-1001','2026-04-26 18:35:00','2026-04-26 18:35:00','2026-04-26 18:35:00',0),(2,3,'YD202604250003',1,3,'PAY2026042509101002','alipay',158.00,'paid','MOCK-ALI-1002','2026-04-25 09:10:00','2026-04-25 09:10:00','2026-04-25 09:10:00',0),(3,4,'YD202604240004',1,4,'PAY2026042420051003','balance',268.00,'paid','MOCK-BAL-1003','2026-04-24 20:05:00','2026-04-24 20:05:00','2026-04-24 20:05:00',0),(4,5,'YD202604200005',1,1,'PAY2026041918101004','wechat',339.00,'paid','MOCK-WX-1004','2026-04-19 18:10:00','2026-04-19 18:10:00','2026-04-19 18:10:00',0),(5,6,'YD202604180006',1,4,'PAY2026041710051005','mock',12800.00,'paid','MOCK-PAY-1005','2026-04-17 10:05:00','2026-04-17 10:05:00','2026-04-17 10:05:00',0),(6,7,'YD202604150007',1,1,'PAY2026041419051006','wechat',104.00,'paid','MOCK-WX-1006','2026-04-14 19:05:00','2026-04-14 19:05:00','2026-04-14 19:05:00',0),(7,8,'YD202604140008',1,2,'PAY2026041318051007','alipay',189.00,'paid','MOCK-ALI-1007','2026-04-13 18:05:00','2026-04-13 18:05:00','2026-04-13 18:05:00',0),(8,9,'YD202604130009',1,3,'PAY2026041219051008','wechat',138.00,'paid','MOCK-WX-1008','2026-04-12 19:05:00','2026-04-12 19:05:00','2026-04-12 19:05:00',0),(9,10,'YD202604120010',1,4,'PAY2026041120031009','balance',268.00,'paid','MOCK-BAL-1009','2026-04-11 20:03:00','2026-04-11 20:03:00','2026-04-11 20:03:00',0),(10,109,'YD202605061238497001',1,1,'PAY202605061238531941','wechat',104.00,'paid','MOCK-WECHAT-109','2026-05-06 12:38:53','2026-05-06 12:38:53','2026-05-06 12:38:53',0),(11,1,'YD202604270001',1,1,'PAY202605061239371785','wechat',129.00,'paid','MOCK-WECHAT-1','2026-05-06 12:39:38','2026-05-06 12:39:37','2026-05-06 12:39:37',0);
/*!40000 ALTER TABLE `payment_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `refund_record`
--

DROP TABLE IF EXISTS `refund_record`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `refund_record` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_id` bigint NOT NULL,
  `order_no` varchar(50) NOT NULL,
  `user_id` bigint NOT NULL,
  `merchant_id` bigint NOT NULL,
  `refund_amount` decimal(10,2) NOT NULL,
  `refund_reason` varchar(255) DEFAULT NULL,
  `refund_status` varchar(20) NOT NULL DEFAULT 'pending',
  `handle_remark` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_refund_record_order_id` (`order_id`),
  KEY `idx_refund_record_status` (`refund_status`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `refund_record`
--

LOCK TABLES `refund_record` WRITE;
/*!40000 ALTER TABLE `refund_record` DISABLE KEYS */;
INSERT INTO `refund_record` VALUES (1,106,'MO202604220006',2,101,12500.00,'用户申请退款','pending','等待管理员处理','2026-04-25 09:00:00','2026-04-25 09:00:00',0),(2,107,'MO202604210007',1,101,158.00,'服务异常退款','refunded','管理员已退款','2026-04-22 09:30:00','2026-04-22 10:18:00',0);
/*!40000 ALTER TABLE `refund_record` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `review`
--

DROP TABLE IF EXISTS `review`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `review` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_id` bigint NOT NULL,
  `order_no` varchar(50) NOT NULL,
  `user_id` bigint NOT NULL,
  `merchant_id` bigint NOT NULL,
  `shop_id` bigint NOT NULL,
  `service_id` bigint NOT NULL,
  `service_name` varchar(100) NOT NULL,
  `user_name` varchar(50) NOT NULL,
  `score` int NOT NULL,
  `attitude_score` int NOT NULL,
  `quality_score` int NOT NULL,
  `punctual_score` int NOT NULL,
  `content` text,
  `anonymous` tinyint NOT NULL DEFAULT '0',
  `reply` text,
  `reply_time` datetime DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'normal',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_review_user_id` (`user_id`),
  KEY `idx_review_service_id` (`service_id`),
  KEY `idx_review_shop_id` (`shop_id`),
  KEY `idx_review_merchant_id` (`merchant_id`),
  KEY `idx_review_order_id` (`order_id`)
) ENGINE=InnoDB AUTO_INCREMENT=109 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `review`
--

LOCK TABLES `review` WRITE;
/*!40000 ALTER TABLE `review` DISABLE KEYS */;
INSERT INTO `review` VALUES (1,5,'YD202604200005',1,1,1,4,'同城搬家服务','小羊驼同学',5,5,5,5,'师傅准时到达，打包和搬运都很细致。',0,'感谢支持，欢迎下次预约。','2026-04-20 15:00:00','normal','2026-04-20 14:30:00','2026-04-20 15:00:00',0),(2,6,'YD202604180006',1,4,4,5,'月嫂育儿护理','小羊驼同学',5,5,5,5,'沟通顺畅，照护专业，家里人都很放心。',0,'谢谢认可，我们会继续保持。','2026-04-18 20:00:00','normal','2026-04-18 19:30:00','2026-04-18 20:00:00',0),(3,7,'YD202604150007',1,1,1,1,'家庭深度保洁','小羊驼同学',5,5,5,5,'保洁很仔细，厨房和卫生间都处理得很干净。',0,NULL,NULL,'normal','2026-04-15 18:30:00','2026-04-15 18:30:00',0),(4,8,'YD202604140008',1,2,2,2,'空调家电深度清洗','小羊驼同学',4,4,5,5,'空调拆洗很专业，整体体验不错。',1,NULL,NULL,'normal','2026-04-14 12:00:00','2026-04-14 12:00:00',0),(5,9,'YD202604130009',1,3,3,3,'水电上门维修','小羊驼同学',5,5,5,4,'故障解决得很快，师傅提前说明了费用。',0,NULL,NULL,'normal','2026-04-13 10:20:00','2026-04-13 10:20:00',0),(6,10,'YD202604120010',1,4,4,8,'老人日常陪护','小羊驼同学',5,5,5,5,'陪护阿姨很细心，沟通也非常耐心。',1,NULL,NULL,'normal','2026-04-12 19:10:00','2026-04-12 19:10:00',0),(101,104,'MO202604240004',1,101,101,108,'小羊驼老人白天陪护','张三',5,5,5,5,'阿姨很细心，陪老人看病全程都很稳妥。',0,'感谢认可，我们会继续保持服务细致度。','2026-04-25 22:00:00','normal','2026-04-25 21:10:00','2026-04-25 22:00:00',0),(102,103,'MO202604250003',1,101,101,101,'小羊驼深度保洁套餐','张三',5,5,5,5,'厨房和卫生间都打扫得很干净。',0,NULL,NULL,'normal','2026-04-26 20:30:00','2026-04-26 20:30:00',0),(103,102,'MO202604260002',2,101,101,103,'小羊驼家庭水电维修','李四',4,4,5,4,'维修专业，希望下次时间再准一点。',0,NULL,NULL,'normal','2026-04-27 19:10:00','2026-04-27 19:10:00',0),(104,101,'MO202604260001',1,101,101,102,'小羊驼空调深度清洗','张三',5,5,5,5,'拆洗过程很专业，空气清新很多。',1,NULL,NULL,'normal','2026-04-28 19:00:00','2026-04-28 19:00:00',0),(105,105,'MO202604230005',1,101,101,104,'小羊驼同城搬家服务','张三',4,4,4,5,'已取消但客服沟通还不错。',1,'很抱歉本次没能顺利服务，后续给您优先安排。','2026-04-24 12:00:00','normal','2026-04-24 10:00:00','2026-04-24 12:00:00',0),(106,107,'MO202604210007',1,101,101,106,'小羊驼管道快速疏通','张三',4,4,4,5,'上门很快，处理也比较及时。',0,NULL,NULL,'normal','2026-04-21 21:00:00','2026-04-21 21:00:00',0),(107,109,'YD202605061238497001',1,1,1,1,'家庭深度保洁','小羊驼同学',5,5,5,5,'good',0,NULL,NULL,'normal','2026-05-06 12:39:16','2026-05-06 12:39:16',0),(108,1,'YD202604270001',1,1,1,1,'家庭深度保洁','小羊驼同学',5,5,5,5,'1',0,NULL,NULL,'normal','2026-05-06 12:39:45','2026-05-06 12:39:45',0);
/*!40000 ALTER TABLE `review` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `service_category`
--

DROP TABLE IF EXISTS `service_category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `service_category` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `code` varchar(50) NOT NULL,
  `icon` varchar(255) DEFAULT NULL,
  `image` varchar(255) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `sort` int NOT NULL DEFAULT '0',
  `status` varchar(20) NOT NULL DEFAULT 'enabled',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `service_category`
--

LOCK TABLES `service_category` WRITE;
/*!40000 ALTER TABLE `service_category` DISABLE KEYS */;
INSERT INTO `service_category` VALUES (1,'家政保洁','cleaning','House','https://images.unsplash.com/photo-1581578731548-c64695cc6952?auto=format&fit=crop&w=600&q=80','日常保洁、深度清洁和擦玻璃等上门清洁服务。',1,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0),(2,'家电清洗','appliance_cleaning','Brush','https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?auto=format&fit=crop&w=600&q=80','空调、油烟机、洗衣机等家电清洗与养护。',2,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0),(3,'上门维修','repair','Tools','https://images.pexels.com/photos/5463585/pexels-photo-5463585.jpeg?auto=compress&cs=tinysrgb&w=600','水电、门锁、灯具等常见家庭维修。',3,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0),(4,'搬家服务','moving','Van','https://images.unsplash.com/photo-1600880292203-757bb62b4baf?auto=format&fit=crop&w=600&q=80','同城搬家、小件搬运和打包运输。',4,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0),(5,'月嫂育儿','maternity','Baby','https://images.unsplash.com/photo-1516627145497-ae6968895b74?auto=format&fit=crop&w=600&q=80','月嫂、育儿嫂和母婴护理服务。',5,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0),(6,'管道疏通','pipe','Connection','https://images.unsplash.com/photo-1585704032915-c3400ca199e7?auto=format&fit=crop&w=600&q=80','厨房、卫生间和下水道疏通。',6,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0),(7,'家具安装','installation','SetUp','https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=600&q=80','家具、灯具和置物架安装服务。',7,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0),(8,'老人陪护','elderly_care','User','https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b?auto=format&fit=crop&w=600&q=80','老人日常照护、陪同就医与陪诊。',8,'enabled','2026-03-20 10:00:00','2026-03-20 10:00:00',0);
/*!40000 ALTER TABLE `service_category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `service_item`
--

DROP TABLE IF EXISTS `service_item`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `service_item` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `merchant_id` bigint NOT NULL,
  `shop_id` bigint NOT NULL,
  `category_id` bigint NOT NULL,
  `category_name` varchar(50) NOT NULL,
  `category_type` varchar(50) NOT NULL,
  `name` varchar(100) NOT NULL,
  `cover_image` varchar(255) DEFAULT NULL,
  `price` decimal(10,2) NOT NULL,
  `original_price` decimal(10,2) DEFAULT NULL,
  `duration` varchar(50) DEFAULT NULL,
  `service_area` varchar(255) DEFAULT NULL,
  `description` varchar(500) DEFAULT NULL,
  `detail` text,
  `process_text` text,
  `guarantee_text` text,
  `precautions_text` text,
  `tags` varchar(255) DEFAULT NULL,
  `score` decimal(3,1) NOT NULL DEFAULT '5.0',
  `sales` int NOT NULL DEFAULT '0',
  `distance` decimal(10,2) DEFAULT '0.00',
  `review_status` varchar(30) NOT NULL DEFAULT 'approved',
  `sale_status` varchar(30) NOT NULL DEFAULT 'online',
  `reject_reason` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_service_item_category_id` (`category_id`),
  KEY `idx_service_item_shop_id` (`shop_id`),
  KEY `idx_service_item_merchant_id` (`merchant_id`),
  KEY `idx_service_item_review_status` (`review_status`),
  KEY `idx_service_item_sale_status` (`sale_status`),
  KEY `idx_service_item_name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=109 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `service_item`
--

LOCK TABLES `service_item` WRITE;
/*!40000 ALTER TABLE `service_item` DISABLE KEYS */;
INSERT INTO `service_item` VALUES (1,1,1,1,'家政保洁','cleaning','家庭深度保洁','https://images.pexels.com/photos/6223039/pexels-photo-6223039.jpeg?auto=compress&cs=tinysrgb&w=960',129.00,169.00,'2小时','番禺 / 天河','覆盖客厅、卧室、厨房和卫生间的基础保洁服务。','适合日常上门清洁，可按房屋面积和清洁强度灵活预约。',NULL,NULL,NULL,'平台热卖,可约今天,含清洁工具',5.0,1486,2.10,'approved','online',NULL,'2026-03-21 10:00:00','2026-03-21 10:00:00',0),(2,2,2,2,'家电清洗','appliance_cleaning','空调家电深度清洗','https://images.pexels.com/photos/9462298/pexels-photo-9462298.jpeg?auto=compress&cs=tinysrgb&w=960',189.00,249.00,'1.5小时','海珠 / 越秀 / 荔湾','支持空调、洗衣机和油烟机等家电深度清洗与除菌。','可按家电类型和数量动态报价，支持拆机清洗。',NULL,NULL,NULL,'除菌洗护,支持拆机,季节保养',4.8,1028,3.50,'approved','online',NULL,'2026-03-22 10:00:00','2026-03-22 10:00:00',0),(3,3,3,3,'上门维修','repair','水电上门维修','https://images.pexels.com/photos/5463585/pexels-photo-5463585.jpeg?auto=compress&cs=tinysrgb&w=960',158.00,198.00,'1小时起','全城 2 小时响应','覆盖灯具、开关、水龙头和电路等常见维修场景。','支持填写故障描述和紧急程度，适合应急维修。',NULL,NULL,NULL,'快速上门,可加急,先检测后维修',4.7,856,1.60,'approved','online',NULL,'2026-03-23 10:00:00','2026-03-23 10:00:00',0),(4,1,1,4,'搬家服务','moving','同城搬家服务','https://images.unsplash.com/photo-1600880292203-757bb62b4baf?auto=format&fit=crop&w=960&q=80',399.00,499.00,'半天','广州市主城区','适合单身公寓和小家庭搬运，支持打包与运输。','支持选择搬家类型、电梯情况和搬运楼层。',NULL,NULL,NULL,'标准打包,可夜间预约,电梯搬运',4.7,498,4.80,'approved','online',NULL,'2026-03-24 10:00:00','2026-03-24 10:00:00',0),(5,4,4,5,'月嫂育儿','maternity','月嫂育儿护理','https://images.unsplash.com/photo-1516627145497-ae6968895b74?auto=format&fit=crop&w=960&q=80',12800.00,13999.00,'26天','天河 / 海珠 / 越秀','提供专业月嫂、育儿嫂和母婴护理服务。','适合产后家庭，可按服务周期和宝宝月龄灵活匹配。',NULL,NULL,NULL,'金牌月嫂,母婴护理,长期服务',5.0,182,5.90,'approved','online',NULL,'2026-03-25 10:00:00','2026-03-25 10:00:00',0),(6,3,3,6,'管道疏通','pipe','管道快速疏通','https://images.unsplash.com/photo-1585704032915-c3400ca199e7?auto=format&fit=crop&w=960&q=80',168.00,218.00,'1小时','全城 2 小时响应','支持厨房、卫生间、马桶和地漏等多场景疏通。','可填写堵塞位置、堵塞程度和是否加急。',NULL,NULL,NULL,'快速响应,明码标价,复堵可检',4.8,716,2.40,'approved','online',NULL,'2026-03-26 10:00:00','2026-03-26 10:00:00',0),(7,1,1,7,'家具安装','installation','家具上门安装','https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=960&q=80',199.00,259.00,'2小时','番禺 / 天河','支持家具、灯具、窗帘和置物架安装与调试。','可配置安装类型、数量以及是否打孔。',NULL,NULL,NULL,'家具灯具,可打孔,安装调试',4.8,564,2.80,'approved','online',NULL,'2026-03-27 10:00:00','2026-03-27 10:00:00',0),(8,4,4,8,'老人陪护','elderly_care','老人日常陪护','https://images.pexels.com/photos/29372693/pexels-photo-29372693.jpeg?auto=compress&cs=tinysrgb&w=960',268.00,328.00,'全天','天河 / 海珠 / 越秀','适合老人居家照护、陪诊和日常陪伴。','支持陪护类型、时长、做饭和陪同就医等配置。',NULL,NULL,NULL,'陪诊陪护,做饭可选,康复辅助',4.9,372,4.20,'approved','online',NULL,'2026-03-28 10:00:00','2026-03-28 10:00:00',0),(101,101,101,1,'家政保洁','cleaning','小羊驼深度保洁套餐','https://images.pexels.com/photos/7641496/pexels-photo-7641496.jpeg?auto=compress&cs=tinysrgb&w=960',188.00,228.00,'3小时','天河区、越秀区','覆盖客厅、卧室、厨房与卫生间的深度清洁。','适合家庭换季焕新、出租房回收等场景。','客服确认预约\n阿姨准时上门\n分区深度清洁\n服务完成验收','实名认证服务人员\n价格透明\n不满意可复洁','贵重物品请提前收纳\n高空外窗需确认安全条件','专业保洁,准时上门,平台热卖',4.9,426,2.10,'approved','online',NULL,'2026-04-01 10:00:00','2026-04-26 14:20:00',0),(102,101,101,2,'家电清洗','appliance_cleaning','小羊驼空调深度清洗','https://images.pexels.com/photos/5463582/pexels-photo-5463582.jpeg?auto=compress&cs=tinysrgb&w=960',219.00,289.00,'2小时','天河区、海珠区','支持挂机与柜机的深度拆洗与除菌保养。','适合夏季高频使用前的清洗与保养。','电话确认机型\n工程师上门检测\n拆洗除菌\n复机试运行','工程师持证上门\n过程可拍照\n服务记录可追溯','请预留通电环境\n高空外机位需提前说明','空调清洗,拆机除菌,季节保养',4.8,292,3.50,'approved','online',NULL,'2026-04-01 11:00:00','2026-04-25 17:30:00',0),(103,101,101,3,'上门维修','repair','小羊驼家庭水电维修','https://images.pexels.com/photos/5691589/pexels-photo-5691589.jpeg?cs=srgb&dl=pexels-kseniachernaya-5691589.jpg&fm=jpg',168.00,198.00,'1小时起','全城 2 小时响应','适合灯具、插座、龙头、门锁等常见家庭维修场景。','先检测后报价，支持紧急上门。','提交故障说明\n客服快速派单\n工程师检测维修\n服务完成回访','明码标价\n夜间可加急\n售后可回访','复杂故障可能需要二次上门\n零部件费用另计','水电维修,快速上门,先检后修',4.7,365,1.60,'approved','online',NULL,'2026-04-01 12:00:00','2026-04-26 09:10:00',0),(104,101,101,4,'搬家服务','moving','小羊驼同城搬家服务','https://images.unsplash.com/photo-1600518464441-9154a4dea21b?auto=format&fit=crop&w=960&q=80',499.00,599.00,'半天','广州市主城区','适合单身公寓与两居室轻量搬迁，含基础打包与搬运。','支持电梯与无电梯楼层搬运。','确认物品清单\n安排车辆师傅\n现场打包搬运\n签收回访','统一调度\n打包耗材可选\n物损协助处理','无电梯需提前备注楼层\n大件家电请说明尺寸','同城搬家,标准打包,夜间预约',4.6,118,4.80,'pending_review','offline',NULL,'2026-04-01 13:00:00','2026-04-24 13:50:00',0),(105,101,101,5,'月嫂育儿','maternity','小羊驼月嫂 26 天住家护理','https://images.pexels.com/photos/7282479/pexels-photo-7282479.jpeg?auto=compress&cs=tinysrgb&w=960',12800.00,13680.00,'26天','天河区、海珠区、越秀区','提供产妇生活照护、月子餐协助与新生儿护理服务。','支持按周期定制与岗前沟通。','顾问沟通需求\n匹配服务人员\n上岗试工确认\n周期服务复盘','资质审核\n岗前培训\n不匹配可协调更换','建议提前 1-2 周预约\n节假日价格会有浮动','金牌月嫂,母婴护理,长期服务',4.9,49,5.90,'approved','online',NULL,'2026-04-01 14:00:00','2026-04-23 11:40:00',0),(106,101,101,6,'管道疏通','pipe','小羊驼管道快速疏通','https://images.unsplash.com/photo-1585704032915-c3400ca199e7?auto=format&fit=crop&w=960&q=80',158.00,199.00,'1小时','全城 2 小时响应','覆盖厨房、地漏、马桶与洗手池等多类堵塞场景。','现场判断堵塞程度并使用合适工具疏通。','确认堵塞位置\n现场检测\n设备疏通\n通水复测','师傅持证上门\n堵塞未解可复查\n费用透明','夜间上门可能加收费用\n重度堵塞请提前说明','厨房卫浴,高压疏通,可加急',4.8,283,2.40,'rejected','offline','服务说明不完整，请补充收费规则。','2026-04-01 15:00:00','2026-04-21 19:10:00',0),(107,101,101,7,'家具安装','installation','小羊驼家具灯具安装','https://images.unsplash.com/photo-1505693416388-ac5ce068fe85?auto=format&fit=crop&w=960&q=80',208.00,268.00,'2小时','天河区、番禺大学城','适合家具、窗帘、置物架与灯具等常见到家安装需求。','服务师傅自带基础工具，按预约清单逐项安装。','确认安装清单\n师傅上门\n安装调试\n验收回访','基础工具自带\n安装后检查\n售后咨询支持','需确认配件齐全\n打孔前需确认墙体条件','家具安装,灯具安装,可打孔',4.8,176,2.80,'draft','offline',NULL,'2026-04-01 16:00:00','2026-04-20 16:00:00',0),(108,101,101,8,'老人陪护','elderly_care','小羊驼老人白天陪护','https://images.unsplash.com/photo-1576765608622-067973a79f53?auto=format&fit=crop&w=960&q=80',268.00,328.00,'全天','天河区、海珠区、越秀区','适合老人日常陪伴、陪诊、简单康复辅助与生活照看。','支持按家庭需求安排陪护阿姨。','沟通老人情况\n安排阿姨\n执行陪护计划\n同步服务记录','异常情况及时通知\n平台顾问跟进\n可续约排班','首次预约建议填写详细需求\n陪诊需提前提供医院信息','日常陪护,陪同就医,支持做饭',4.9,137,4.20,'approved','offline',NULL,'2026-04-01 17:00:00','2026-04-26 08:30:00',0);
/*!40000 ALTER TABLE `service_item` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `service_option_config`
--

DROP TABLE IF EXISTS `service_option_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `service_option_config` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `service_id` bigint NOT NULL,
  `category_type` varchar(50) NOT NULL,
  `option_key` varchar(50) NOT NULL,
  `option_label` varchar(100) NOT NULL,
  `option_type` varchar(30) NOT NULL,
  `option_values` text,
  `required` tinyint NOT NULL DEFAULT '0',
  `sort` int NOT NULL DEFAULT '0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=127 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `service_option_config`
--

LOCK TABLES `service_option_config` WRITE;
/*!40000 ALTER TABLE `service_option_config` DISABLE KEYS */;
INSERT INTO `service_option_config` VALUES (1,1,'cleaning','clean_type','清洁类型','select','深度保洁,日常保洁,开荒保洁',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(2,1,'cleaning','house_area','房屋面积','select','60㎡以下,60-100㎡,100㎡以上',1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(3,1,'cleaning','need_glass','是否擦玻璃','radio','是,否',0,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(4,1,'cleaning','need_kitchen','是否厨房深清','radio','是,否',0,4,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(5,2,'appliance_cleaning','appliance_type','家电类型','select','空调,洗衣机,油烟机,冰箱',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(6,2,'appliance_cleaning','quantity','清洗数量','select','1台,2台,3台及以上',1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(7,2,'appliance_cleaning','need_disassembly','是否拆机清洗','radio','是,否',0,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(8,3,'repair','repair_type','维修类型','select','灯具维修,水龙头维修,门锁维修,电路检修',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(9,3,'repair','fault_desc','故障描述','input',NULL,1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(10,3,'repair','urgency','紧急程度','radio','普通,加急',0,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(11,4,'moving','moving_type','搬家类型','select','单身公寓,两居室,三居室以上,小件搬运',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(12,4,'moving','has_elevator','是否有电梯','radio','有,无',1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(13,4,'moving','floor','搬运楼层','select','1-3层,4-6层,7层以上',1,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(14,5,'maternity','service_type','服务类型','select','住家月嫂,白班月嫂,育儿嫂',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(15,5,'maternity','service_cycle','服务周期','select','26天,42天,52天',1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(16,5,'maternity','baby_age','宝宝月龄','select','0-1月,1-3月,3-6月',0,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(17,6,'pipe','pipe_position','疏通位置','select','厨房下水,卫生间下水,马桶,地漏',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(18,6,'pipe','block_level','堵塞程度','select','轻度,中度,重度',1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(19,6,'pipe','urgent','是否加急','radio','是,否',0,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(20,7,'installation','install_type','安装类型','select','家具,灯具,窗帘,置物架',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(21,7,'installation','install_count','安装数量','select','1件,2-3件,4件以上',1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(22,7,'installation','need_drill','是否打孔','radio','是,否',0,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(23,8,'elderly_care','care_type','陪护类型','select','日常照护,陪诊服务,居家看护',1,1,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(24,8,'elderly_care','care_duration','服务时长','select','半天,全天,长期',1,2,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(25,8,'elderly_care','need_cooking','是否做饭','radio','是,否',0,3,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(26,8,'elderly_care','need_medical','是否陪同就医','radio','是,否',0,4,'2026-03-30 10:00:00','2026-03-30 10:00:00',0),(101,101,'cleaning','cleanType','清洁类型','select','日常保洁,深度保洁,开荒保洁',1,1,'2026-04-01 10:10:00','2026-04-01 10:10:00',0),(102,101,'cleaning','houseArea','房屋面积','select','60平以下,60-100平,100-150平,150平以上',1,2,'2026-04-01 10:10:00','2026-04-01 10:10:00',0),(103,101,'cleaning','supportGlass','是否支持擦玻璃','radio','支持,不支持',0,3,'2026-04-01 10:10:00','2026-04-01 10:10:00',0),(104,101,'cleaning','supportKitchen','是否支持厨房深度清洁','radio','支持,不支持',0,4,'2026-04-01 10:10:00','2026-04-01 10:10:00',0),(105,102,'appliance_cleaning','applianceType','家电类型','select','空调,油烟机,冰箱,洗衣机',1,1,'2026-04-01 11:10:00','2026-04-01 11:10:00',0),(106,102,'appliance_cleaning','cleanCount','清洗数量','select','1台,2台,3台,4台及以上',1,2,'2026-04-01 11:10:00','2026-04-01 11:10:00',0),(107,102,'appliance_cleaning','supportDisassembly','是否支持拆机清洗','radio','支持,不支持',0,3,'2026-04-01 11:10:00','2026-04-01 11:10:00',0),(108,103,'repair','repairType','维修类型','select','水电维修,灯具维修,门锁维修,卫浴维修',1,1,'2026-04-01 12:10:00','2026-04-01 12:10:00',0),(109,103,'repair','faultDesc','故障描述','textarea',NULL,1,2,'2026-04-01 12:10:00','2026-04-01 12:10:00',0),(110,103,'repair','urgency','紧急程度','select','普通,加急',0,3,'2026-04-01 12:10:00','2026-04-01 12:10:00',0),(111,104,'moving','movingType','搬家类型','select','同城搬家,办公室搬迁,家具搬运',1,1,'2026-04-01 13:10:00','2026-04-01 13:10:00',0),(112,104,'moving','hasElevator','是否有电梯','radio','有电梯,无电梯',1,2,'2026-04-01 13:10:00','2026-04-01 13:10:00',0),(113,104,'moving','floorLevel','搬运楼层','input',NULL,1,3,'2026-04-01 13:10:00','2026-04-01 13:10:00',0),(114,105,'maternity','serviceType','服务类型','select','月嫂,育儿嫂,产后护理',1,1,'2026-04-01 14:10:00','2026-04-01 14:10:00',0),(115,105,'maternity','serviceCycle','服务周期','select','7天,15天,26天,30天',1,2,'2026-04-01 14:10:00','2026-04-01 14:10:00',0),(116,105,'maternity','babyMonthAge','宝宝月龄','select','未出生,0-3个月,3-6个月,6个月以上',0,3,'2026-04-01 14:10:00','2026-04-01 14:10:00',0),(117,106,'pipe','pipePosition','疏通位置','select','厨房,卫生间,马桶,地漏,阳台',1,1,'2026-04-01 15:10:00','2026-04-01 15:10:00',0),(118,106,'pipe','blockLevel','堵塞程度','select','轻微,中等,严重',1,2,'2026-04-01 15:10:00','2026-04-01 15:10:00',0),(119,106,'pipe','urgency','紧急程度','select','普通,加急',0,3,'2026-04-01 15:10:00','2026-04-01 15:10:00',0),(120,107,'installation','installationType','安装类型','select','家具,灯具,窗帘,置物架',1,1,'2026-04-01 16:10:00','2026-04-01 16:10:00',0),(121,107,'installation','installCount','安装数量','select','1件,2件,3件,4件及以上',1,2,'2026-04-01 16:10:00','2026-04-01 16:10:00',0),(122,107,'installation','needDrill','是否打孔','radio','需要,不需要',0,3,'2026-04-01 16:10:00','2026-04-01 16:10:00',0),(123,108,'elderly_care','careType','陪护类型','select','日常陪护,陪同就医,康复陪护',1,1,'2026-04-01 17:10:00','2026-04-01 17:10:00',0),(124,108,'elderly_care','serviceDuration','服务时长','select','半天,全天,3天,7天',1,2,'2026-04-01 17:10:00','2026-04-01 17:10:00',0),(125,108,'elderly_care','supportCooking','是否做饭','radio','支持,不支持',0,3,'2026-04-01 17:10:00','2026-04-01 17:10:00',0),(126,108,'elderly_care','supportMedical','是否陪同就医','radio','支持,不支持',0,4,'2026-04-01 17:10:00','2026-04-01 17:10:00',0);
/*!40000 ALTER TABLE `service_option_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shop`
--

DROP TABLE IF EXISTS `shop`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `shop` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `merchant_id` bigint NOT NULL,
  `shop_name` varchar(100) NOT NULL,
  `logo` varchar(255) DEFAULT NULL,
  `cover` varchar(255) DEFAULT NULL,
  `description` text,
  `phone` varchar(20) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `longitude` decimal(10,6) DEFAULT NULL,
  `latitude` decimal(10,6) DEFAULT NULL,
  `service_area` varchar(255) DEFAULT NULL,
  `business_hours` varchar(100) DEFAULT NULL,
  `main_services` varchar(255) DEFAULT NULL,
  `score` decimal(3,1) NOT NULL DEFAULT '5.0',
  `status` varchar(20) NOT NULL DEFAULT 'open',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=102 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shop`
--

LOCK TABLES `shop` WRITE;
/*!40000 ALTER TABLE `shop` DISABLE KEYS */;
INSERT INTO `shop` VALUES (1,1,'暖屋家政服务中心','https://images.unsplash.com/photo-1573497019940-1c28c88b4f3e?auto=format&fit=crop&w=240&q=80','https://images.unsplash.com/photo-1581578731548-c64695cc6952?auto=format&fit=crop&w=1200&q=80','提供保洁、搬家和家具安装等到家服务，适合家庭与租房用户。','020-86668888','广州市番禺区大学城外环西路 100 号',113.392100,23.057700,'番禺 / 天河','08:00-21:00','家政保洁,搬家服务,家具安装',5.0,'open','2026-03-10 10:00:00','2026-03-10 10:00:00',0),(2,2,'蓝鲸家电养护','https://images.unsplash.com/photo-1560250097-0b93528c311a?auto=format&fit=crop&w=240&q=80','https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?auto=format&fit=crop&w=1200&q=80','专注空调、油烟机和洗衣机等家电深度清洗与除菌养护。','020-87776666','广州市海珠区江南大道中 88 号',113.277800,23.093300,'海珠 / 越秀 / 荔湾','09:00-20:30','家电清洗',4.8,'open','2026-03-11 10:00:00','2026-03-11 10:00:00',0),(3,3,'安心快修服务站','https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=240&q=80','https://images.pexels.com/photos/5463585/pexels-photo-5463585.jpeg?auto=compress&cs=tinysrgb&w=1200','覆盖水电维修、管道疏通等紧急上门场景，全城响应。','020-89990000','广州市白云区机场路 378 号',113.255200,23.170200,'全城 2 小时响应','07:30-23:00','上门维修,管道疏通',4.7,'open','2026-03-12 10:00:00','2026-03-12 10:00:00',0),(4,4,'星愿陪护中心','https://images.unsplash.com/photo-1544005313-94ddf0286df2?auto=format&fit=crop&w=240&q=80','https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b?auto=format&fit=crop&w=1200&q=80','提供月嫂育儿和老人陪护服务，适合长期照护需求。','020-85550000','广州市天河区体育东路 128 号',113.329100,23.132900,'天河 / 海珠 / 越秀','08:30-18:30','月嫂育儿,老人陪护',4.9,'open','2026-03-13 10:00:00','2026-03-13 10:00:00',0),(101,101,'小羊驼到家服务中心','https://images.unsplash.com/photo-1556157382-97eda2d62296?auto=format&fit=crop&w=240&q=80','https://images.unsplash.com/photo-1520607162513-77705c0f0d4a?auto=format&fit=crop&w=1400&q=80','提供专业家政、清洗、维修、陪护等本地生活上门服务。','13800000002','广州市天河区某某路 88 号 12 楼',113.324500,23.123300,'天河区、越秀区、海珠区','08:00-22:00','家政保洁,家电清洗,老人陪护',4.9,'open','2026-04-01 09:00:00','2026-04-01 09:00:00',0);
/*!40000 ALTER TABLE `shop` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `system_config`
--

DROP TABLE IF EXISTS `system_config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `system_config` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `config_key` varchar(100) NOT NULL,
  `config_value` text,
  `config_group` varchar(50) NOT NULL DEFAULT 'basic',
  `description` varchar(255) DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_system_config_key` (`config_key`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `system_config`
--

LOCK TABLES `system_config` WRITE;
/*!40000 ALTER TABLE `system_config` DISABLE KEYS */;
INSERT INTO `system_config` VALUES (1,'platform_name','小羊驼本地生活服务平台','basic','平台名称','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(2,'platform_logo','https://dummyimage.com/320x120/eaf1ff/2f6bff&text=%E5%B0%8F%E7%BE%8A%E9%A9%BC','basic','平台 Logo','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(3,'customer_service_phone','400-808-2026','basic','客服电话','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(4,'default_city','广州','basic','默认城市','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(5,'order_auto_cancel_minutes','30','switch','订单自动取消时间','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(6,'merchant_audit_enabled','true','switch','商家审核开关','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(7,'service_audit_enabled','true','switch','服务审核开关','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(8,'wechat_pay_enabled','true','third_party','微信支付开关','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(9,'map_api_key','mock-map-key','third_party','地图 API Key','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(10,'sms_enabled','true','third_party','短信开关','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(11,'service_agreement','用户使用平台服务前，请认真阅读服务协议。','policy','服务协议','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(12,'privacy_policy','平台将按照隐私政策收集和保护用户信息。','policy','隐私政策','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(13,'payment_config_placeholder','预留微信支付和支付宝配置','third_party','支付配置占位','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(14,'map_config_placeholder','预留高德地图和腾讯地图配置','third_party','地图配置占位','2026-04-01 08:00:00','2026-04-01 08:00:00',0),(15,'sms_config_placeholder','预留短信供应商配置','third_party','短信配置占位','2026-04-01 08:00:00','2026-04-01 08:00:00',0);
/*!40000 ALTER TABLE `system_config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `password` varchar(255) NOT NULL,
  `avatar` varchar(255) DEFAULT NULL,
  `gender` varchar(20) DEFAULT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'normal',
  `last_login_time` datetime DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_phone` (`phone`),
  KEY `idx_user_phone` (`phone`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'小羊驼同学','13800000001','$2a$10$M0UZ6qy8R7ufbXl0QHN12uormq3jiYlF2pVMPogHO00JAnr6j02y2','https://images.unsplash.com/photo-1494790108377-be9c29b29330?auto=format&fit=crop&w=220&q=80','女','normal','2026-05-10 19:49:47','2026-04-01 09:00:00','2026-05-06 12:35:04',0),(2,'广科阿杰','13800000002','$2a$10$UvbjEr5Tk341jFYO9oblUuOdU09Zngo.bNGK1OPkR3JcAzOnSwr9C','https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=220&q=80','男','normal',NULL,'2026-04-02 09:00:00','2026-05-06 12:35:04',0),(3,'体验用户','13800000003','$2a$10$/es4svdXgXr6JkXitapBiuoYrZqziMCLylCFZ22u2qnvWCQH3wY2W','https://images.unsplash.com/photo-1544005313-94ddf0286df2?auto=format&fit=crop&w=220&q=80','女','disabled',NULL,'2026-04-03 09:00:00','2026-05-06 12:35:04',0),(4,'codex_reg_test','13953806994','$2a$10$GVGPussIzREzlcKhEEJoq.uWJb2wTu08kMdc5NSto5plEuiJj0RsK',NULL,NULL,'normal','2026-05-09 21:25:27','2026-05-09 21:25:07','2026-05-09 21:25:07',0),(5,'skkk','13333333333','$2a$10$ZF8eBiH86IJ8b3Na6MHd/.OPKqzgwasjZZKZ3I2/dw1sRtN3lzOda',NULL,NULL,'normal',NULL,'2026-05-10 19:28:57','2026-05-10 19:28:57',0);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_address`
--

DROP TABLE IF EXISTS `user_address`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_address` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL,
  `contact_name` varchar(50) NOT NULL,
  `contact_phone` varchar(20) NOT NULL,
  `area` varchar(100) NOT NULL,
  `detail` varchar(255) NOT NULL,
  `door_no` varchar(100) DEFAULT NULL,
  `longitude` decimal(10,6) DEFAULT NULL,
  `latitude` decimal(10,6) DEFAULT NULL,
  `is_default` tinyint NOT NULL DEFAULT '0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_user_address_user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_address`
--

LOCK TABLES `user_address` WRITE;
/*!40000 ALTER TABLE `user_address` DISABLE KEYS */;
INSERT INTO `user_address` VALUES (1,1,'小羊驼同学','13800000001','广东省广州市番禺区','大学城外环西路 100 号 A 栋','601',113.392400,23.057100,1,'2026-04-10 10:00:00','2026-04-10 10:00:00',0),(2,1,'小羊驼同学','13800000001','广东省广州市天河区','珠江新城花城大道 66 号 2 栋','1002',113.324500,23.123300,0,'2026-04-12 10:00:00','2026-04-12 10:00:00',0),(3,2,'广科阿杰','13800000002','广东省广州市海珠区','江南大道中 88 号','1201',113.277800,23.093300,1,'2026-04-13 10:00:00','2026-04-13 10:00:00',0),(4,1,'小羊驼同学','13800000001','广东省江门市蓬江区环市街道广场西路五邑华侨广场','广东省江门市蓬江区环市街道广场西路五邑华侨广场','',113.083576,22.613683,0,'2026-05-06 12:38:49','2026-05-06 12:38:49',0);
/*!40000 ALTER TABLE `user_address` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_coupon`
--

DROP TABLE IF EXISTS `user_coupon`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_coupon` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NOT NULL,
  `coupon_id` bigint NOT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'unused',
  `receive_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `use_time` datetime DEFAULT NULL,
  `order_id` bigint DEFAULT NULL,
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  KEY `idx_user_coupon_user_id` (`user_id`),
  KEY `idx_user_coupon_coupon_id` (`coupon_id`),
  KEY `idx_user_coupon_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_coupon`
--

LOCK TABLES `user_coupon` WRITE;
/*!40000 ALTER TABLE `user_coupon` DISABLE KEYS */;
INSERT INTO `user_coupon` VALUES (1,1,1,'used','2026-04-10 12:00:00','2026-04-26 18:35:00',2,'2026-04-10 12:00:00','2026-04-26 18:35:00',0),(2,1,2,'used','2026-04-11 12:00:00','2026-05-06 12:38:53',109,'2026-04-11 12:00:00','2026-04-11 12:00:00',0),(3,1,4,'unused','2026-04-12 12:00:00',NULL,NULL,'2026-04-12 12:00:00','2026-04-12 12:00:00',0),(4,1,5,'used','2026-04-01 12:00:00','2026-04-20 10:10:00',5,'2026-04-01 12:00:00','2026-04-20 10:10:00',0),(5,1,3,'expired','2026-03-20 12:00:00',NULL,NULL,'2026-03-20 12:00:00','2026-04-01 12:00:00',0);
/*!40000 ALTER TABLE `user_coupon` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping routines for database 'xiaoyangtuo_o2o'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-11  4:04:59
