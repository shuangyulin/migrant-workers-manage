-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: ssm10vz9c0a
-- ------------------------------------------------------
-- Server version	5.7.31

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
-- Current Database: `ssm10vz9c0a`
--

/*!40000 DROP DATABASE IF EXISTS `ssm10vz9c0a`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `ssm10vz9c0a` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `ssm10vz9c0a`;

--
-- Table structure for table `chatmessage`
--

DROP TABLE IF EXISTS `chatmessage`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chatmessage` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `fid` bigint(20) NOT NULL COMMENT '好友用户ID',
  `content` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '内容',
  `format` int(11) DEFAULT NULL COMMENT '格式(1:文字，2:图片)',
  `isread` int(11) DEFAULT '0' COMMENT '消息已读(0:未读，1:已读)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='消息表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chatmessage`
--

LOCK TABLES `chatmessage` WRITE;
/*!40000 ALTER TABLE `chatmessage` DISABLE KEYS */;
/*!40000 ALTER TABLE `chatmessage` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(100) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL),(2,'picture2','upload/picture2.jpg',NULL),(3,'picture3','upload/picture3.jpg',NULL);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `dianzihetong`
--

DROP TABLE IF EXISTS `dianzihetong`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `dianzihetong` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `hetongbianhao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '合同编号',
  `hetongmingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '合同名称',
  `hetongfenlei` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '合同分类',
  `hetongfujian` longtext COLLATE utf8mb4_unicode_ci COMMENT '合同附件',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `shoujihaoma` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号码',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业账号',
  `youxiaoqizhi` date DEFAULT NULL COMMENT '有效期至',
  `shangchuanshijian` date DEFAULT NULL COMMENT '上传时间',
  `hetongneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '合同内容',
  PRIMARY KEY (`id`),
  UNIQUE KEY `hetongbianhao` (`hetongbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='电子合同';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `dianzihetong`
--

LOCK TABLES `dianzihetong` WRITE;
/*!40000 ALTER TABLE `dianzihetong` DISABLE KEYS */;
INSERT INTO `dianzihetong` VALUES (1,'2025-05-06 04:41:23','合同编号1','合同名称1','合同分类1','','账号1','姓名1','手机号码1','企业账号1','2025-05-06','2025-05-06','合同内容1'),(2,'2025-05-06 04:41:23','合同编号2','合同名称2','合同分类2','','账号2','姓名2','手机号码2','企业账号2','2025-05-06','2025-05-06','合同内容2'),(3,'2025-05-06 04:41:23','合同编号3','合同名称3','合同分类3','','账号3','姓名3','手机号码3','企业账号3','2025-05-06','2025-05-06','合同内容3'),(4,'2025-05-06 04:41:23','合同编号4','合同名称4','合同分类4','','账号4','姓名4','手机号码4','企业账号4','2025-05-06','2025-05-06','合同内容4'),(5,'2025-05-06 04:41:23','合同编号5','合同名称5','合同分类5','','账号5','姓名5','手机号码5','企业账号5','2025-05-06','2025-05-06','合同内容5'),(6,'2025-05-06 04:41:23','合同编号6','合同名称6','合同分类6','','账号6','姓名6','手机号码6','企业账号6','2025-05-06','2025-05-06','合同内容6'),(7,'2025-05-06 04:41:23','合同编号7','合同名称7','合同分类7','','账号7','姓名7','手机号码7','企业账号7','2025-05-06','2025-05-06','合同内容7'),(8,'2025-05-06 04:41:23','合同编号8','合同名称8','合同分类8','','账号8','姓名8','手机号码8','企业账号8','2025-05-06','2025-05-06','合同内容8');
/*!40000 ALTER TABLE `dianzihetong` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `friend`
--

DROP TABLE IF EXISTS `friend`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `friend` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `fid` bigint(20) NOT NULL COMMENT '好友用户ID',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '角色',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `alias` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '别名',
  `type` int(11) DEFAULT '0' COMMENT '类型(0:好友申请，1:好友，2:消息)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='好友表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `friend`
--

LOCK TABLES `friend` WRITE;
/*!40000 ALTER TABLE `friend` DISABLE KEYS */;
/*!40000 ALTER TABLE `friend` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hetongfenlei`
--

DROP TABLE IF EXISTS `hetongfenlei`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hetongfenlei` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `hetongfenlei` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '合同分类',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='合同分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hetongfenlei`
--

LOCK TABLES `hetongfenlei` WRITE;
/*!40000 ALTER TABLE `hetongfenlei` DISABLE KEYS */;
INSERT INTO `hetongfenlei` VALUES (1,'2025-05-06 04:41:23','合同分类1'),(2,'2025-05-06 04:41:23','合同分类2'),(3,'2025-05-06 04:41:23','合同分类3'),(4,'2025-05-06 04:41:23','合同分类4'),(5,'2025-05-06 04:41:23','合同分类5'),(6,'2025-05-06 04:41:23','合同分类6'),(7,'2025-05-06 04:41:23','合同分类7'),(8,'2025-05-06 04:41:23','合同分类8');
/*!40000 ALTER TABLE `hetongfenlei` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `jiufendiaojie`
--

DROP TABLE IF EXISTS `jiufendiaojie`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `jiufendiaojie` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tousubianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '投诉编号',
  `biaoti` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '标题',
  `tousushijian` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '投诉时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `shoujihaoma` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号码',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业账号',
  `qiyemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业名称',
  `chulishijian` datetime DEFAULT NULL COMMENT '处理时间',
  `chulineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '处理内容',
  `chulijieguo` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '处理结果',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='纠纷调解';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `jiufendiaojie`
--

LOCK TABLES `jiufendiaojie` WRITE;
/*!40000 ALTER TABLE `jiufendiaojie` DISABLE KEYS */;
INSERT INTO `jiufendiaojie` VALUES (1,'2025-05-06 04:41:23','投诉编号1','标题1','投诉时间1','账号1','姓名1','手机号码1','企业账号1','企业名称1','2025-05-06 12:41:23','处理内容1','处理结果1'),(2,'2025-05-06 04:41:23','投诉编号2','标题2','投诉时间2','账号2','姓名2','手机号码2','企业账号2','企业名称2','2025-05-06 12:41:23','处理内容2','处理结果2'),(3,'2025-05-06 04:41:23','投诉编号3','标题3','投诉时间3','账号3','姓名3','手机号码3','企业账号3','企业名称3','2025-05-06 12:41:23','处理内容3','处理结果3'),(4,'2025-05-06 04:41:23','投诉编号4','标题4','投诉时间4','账号4','姓名4','手机号码4','企业账号4','企业名称4','2025-05-06 12:41:23','处理内容4','处理结果4'),(5,'2025-05-06 04:41:23','投诉编号5','标题5','投诉时间5','账号5','姓名5','手机号码5','企业账号5','企业名称5','2025-05-06 12:41:23','处理内容5','处理结果5'),(6,'2025-05-06 04:41:23','投诉编号6','标题6','投诉时间6','账号6','姓名6','手机号码6','企业账号6','企业名称6','2025-05-06 12:41:23','处理内容6','处理结果6'),(7,'2025-05-06 04:41:23','投诉编号7','标题7','投诉时间7','账号7','姓名7','手机号码7','企业账号7','企业名称7','2025-05-06 12:41:23','处理内容7','处理结果7'),(8,'2025-05-06 04:41:23','投诉编号8','标题8','投诉时间8','账号8','姓名8','手机号码8','企业账号8','企业名称8','2025-05-06 12:41:23','处理内容8','处理结果8');
/*!40000 ALTER TABLE `jiufendiaojie` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `juzhuzhengshenqing`
--

DROP TABLE IF EXISTS `juzhuzhengshenqing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `juzhuzhengshenqing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shenqingbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申请编号',
  `shenqingziliao` longtext COLLATE utf8mb4_unicode_ci COMMENT '申请资料',
  `xianjudizhi` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '现居地址',
  `hujidizhi` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '户籍地址',
  `shenqingshijian` datetime DEFAULT NULL COMMENT '申请时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `shoujihaoma` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号码',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业账号',
  `shenqingyuanyin` longtext COLLATE utf8mb4_unicode_ci COMMENT '申请原因',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shenqingbianhao` (`shenqingbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='居住证申请';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `juzhuzhengshenqing`
--

LOCK TABLES `juzhuzhengshenqing` WRITE;
/*!40000 ALTER TABLE `juzhuzhengshenqing` DISABLE KEYS */;
INSERT INTO `juzhuzhengshenqing` VALUES (1,'2025-05-06 04:41:23','1111111111','','现居地址1','户籍地址1','2025-05-06 12:41:23','账号1','姓名1','手机号码1','企业账号1','申请原因1','是',''),(2,'2025-05-06 04:41:23','2222222222','','现居地址2','户籍地址2','2025-05-06 12:41:23','账号2','姓名2','手机号码2','企业账号2','申请原因2','是',''),(3,'2025-05-06 04:41:23','3333333333','','现居地址3','户籍地址3','2025-05-06 12:41:23','账号3','姓名3','手机号码3','企业账号3','申请原因3','是',''),(4,'2025-05-06 04:41:23','4444444444','','现居地址4','户籍地址4','2025-05-06 12:41:23','账号4','姓名4','手机号码4','企业账号4','申请原因4','是',''),(5,'2025-05-06 04:41:23','5555555555','','现居地址5','户籍地址5','2025-05-06 12:41:23','账号5','姓名5','手机号码5','企业账号5','申请原因5','是',''),(6,'2025-05-06 04:41:23','6666666666','','现居地址6','户籍地址6','2025-05-06 12:41:23','账号6','姓名6','手机号码6','企业账号6','申请原因6','是',''),(7,'2025-05-06 04:41:23','7777777777','','现居地址7','户籍地址7','2025-05-06 12:41:23','账号7','姓名7','手机号码7','企业账号7','申请原因7','是',''),(8,'2025-05-06 04:41:23','8888888888','','现居地址8','户籍地址8','2025-05-06 12:41:23','账号8','姓名8','手机号码8','企业账号8','申请原因8','是','');
/*!40000 ALTER TABLE `juzhuzhengshenqing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `qiyeguanliyuan`
--

DROP TABLE IF EXISTS `qiyeguanliyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `qiyeguanliyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '企业账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `qiyemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '企业名称',
  `fuzeren` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '负责人',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `nianling` int(11) DEFAULT NULL COMMENT '年龄',
  `lianxifangshi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `yingyezhizhao` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '营业执照',
  `shequ` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '社区',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`),
  UNIQUE KEY `qiyezhanghao` (`qiyezhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='企业管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `qiyeguanliyuan`
--

LOCK TABLES `qiyeguanliyuan` WRITE;
/*!40000 ALTER TABLE `qiyeguanliyuan` DISABLE KEYS */;
INSERT INTO `qiyeguanliyuan` VALUES (21,'2025-05-06 04:41:22','企业账号1','123456','企业名称1','负责人1','男',1,'13823888881','','社区1','upload/qiyeguanliyuan_touxiang1.jpg'),(22,'2025-05-06 04:41:22','企业账号2','123456','企业名称2','负责人2','男',2,'13823888882','','社区2','upload/qiyeguanliyuan_touxiang2.jpg'),(23,'2025-05-06 04:41:22','企业账号3','123456','企业名称3','负责人3','男',3,'13823888883','','社区3','upload/qiyeguanliyuan_touxiang3.jpg'),(24,'2025-05-06 04:41:22','企业账号4','123456','企业名称4','负责人4','男',4,'13823888884','','社区4','upload/qiyeguanliyuan_touxiang4.jpg'),(25,'2025-05-06 04:41:22','企业账号5','123456','企业名称5','负责人5','男',5,'13823888885','','社区5','upload/qiyeguanliyuan_touxiang5.jpg'),(26,'2025-05-06 04:41:22','企业账号6','123456','企业名称6','负责人6','男',6,'13823888886','','社区6','upload/qiyeguanliyuan_touxiang6.jpg'),(27,'2025-05-06 04:41:22','企业账号7','123456','企业名称7','负责人7','男',7,'13823888887','','社区7','upload/qiyeguanliyuan_touxiang7.jpg'),(28,'2025-05-06 04:41:22','企业账号8','123456','企业名称8','负责人8','男',8,'13823888888','','社区8','upload/qiyeguanliyuan_touxiang8.jpg');
/*!40000 ALTER TABLE `qiyeguanliyuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shequ`
--

DROP TABLE IF EXISTS `shequ`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shequ` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shequ` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '社区',
  `dizhi` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '地址',
  `jianjie` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社区';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shequ`
--

LOCK TABLES `shequ` WRITE;
/*!40000 ALTER TABLE `shequ` DISABLE KEYS */;
INSERT INTO `shequ` VALUES (1,'2025-05-06 04:41:23','社区1','地址1','简介1'),(2,'2025-05-06 04:41:23','社区2','地址2','简介2'),(3,'2025-05-06 04:41:23','社区3','地址3','简介3'),(4,'2025-05-06 04:41:23','社区4','地址4','简介4'),(5,'2025-05-06 04:41:23','社区5','地址5','简介5'),(6,'2025-05-06 04:41:23','社区6','地址6','简介6'),(7,'2025-05-06 04:41:23','社区7','地址7','简介7'),(8,'2025-05-06 04:41:23','社区8','地址8','简介8');
/*!40000 ALTER TABLE `shequ` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shequgonggao`
--

DROP TABLE IF EXISTS `shequgonggao`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shequgonggao` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `biaoti` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `fengmian` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `jianjie` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `neirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '内容',
  `faburiqi` date DEFAULT NULL COMMENT '发布日期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社区公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shequgonggao`
--

LOCK TABLES `shequgonggao` WRITE;
/*!40000 ALTER TABLE `shequgonggao` DISABLE KEYS */;
INSERT INTO `shequgonggao` VALUES (1,'2025-05-06 04:41:23','标题1','upload/shequgonggao_fengmian1.jpg,upload/shequgonggao_fengmian2.jpg,upload/shequgonggao_fengmian3.jpg','简介1','内容1','2025-05-06'),(2,'2025-05-06 04:41:23','标题2','upload/shequgonggao_fengmian2.jpg,upload/shequgonggao_fengmian3.jpg,upload/shequgonggao_fengmian4.jpg','简介2','内容2','2025-05-06'),(3,'2025-05-06 04:41:23','标题3','upload/shequgonggao_fengmian3.jpg,upload/shequgonggao_fengmian4.jpg,upload/shequgonggao_fengmian5.jpg','简介3','内容3','2025-05-06'),(4,'2025-05-06 04:41:23','标题4','upload/shequgonggao_fengmian4.jpg,upload/shequgonggao_fengmian5.jpg,upload/shequgonggao_fengmian6.jpg','简介4','内容4','2025-05-06'),(5,'2025-05-06 04:41:23','标题5','upload/shequgonggao_fengmian5.jpg,upload/shequgonggao_fengmian6.jpg,upload/shequgonggao_fengmian7.jpg','简介5','内容5','2025-05-06'),(6,'2025-05-06 04:41:23','标题6','upload/shequgonggao_fengmian6.jpg,upload/shequgonggao_fengmian7.jpg,upload/shequgonggao_fengmian8.jpg','简介6','内容6','2025-05-06'),(7,'2025-05-06 04:41:23','标题7','upload/shequgonggao_fengmian7.jpg,upload/shequgonggao_fengmian8.jpg,upload/shequgonggao_fengmian1.jpg','简介7','内容7','2025-05-06'),(8,'2025-05-06 04:41:23','标题8','upload/shequgonggao_fengmian8.jpg,upload/shequgonggao_fengmian1.jpg,upload/shequgonggao_fengmian2.jpg','简介8','内容8','2025-05-06');
/*!40000 ALTER TABLE `shequgonggao` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shequguanliyuan`
--

DROP TABLE IF EXISTS `shequguanliyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `shequguanliyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `guanlizhanghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '管理账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `guanlixingming` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '管理姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '性别',
  `nianling` int(11) DEFAULT NULL COMMENT '年龄',
  `lianxifangshi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`),
  UNIQUE KEY `guanlizhanghao` (`guanlizhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='社区管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shequguanliyuan`
--

LOCK TABLES `shequguanliyuan` WRITE;
/*!40000 ALTER TABLE `shequguanliyuan` DISABLE KEYS */;
INSERT INTO `shequguanliyuan` VALUES (11,'2025-05-06 04:41:22','管理账号1','123456','管理姓名1','男',1,'13823888881','upload/shequguanliyuan_touxiang1.jpg'),(12,'2025-05-06 04:41:22','管理账号2','123456','管理姓名2','男',2,'13823888882','upload/shequguanliyuan_touxiang2.jpg'),(13,'2025-05-06 04:41:22','管理账号3','123456','管理姓名3','男',3,'13823888883','upload/shequguanliyuan_touxiang3.jpg'),(14,'2025-05-06 04:41:22','管理账号4','123456','管理姓名4','男',4,'13823888884','upload/shequguanliyuan_touxiang4.jpg'),(15,'2025-05-06 04:41:22','管理账号5','123456','管理姓名5','男',5,'13823888885','upload/shequguanliyuan_touxiang5.jpg'),(16,'2025-05-06 04:41:22','管理账号6','123456','管理姓名6','男',6,'13823888886','upload/shequguanliyuan_touxiang6.jpg'),(17,'2025-05-06 04:41:22','管理账号7','123456','管理姓名7','男',7,'13823888887','upload/shequguanliyuan_touxiang7.jpg'),(18,'2025-05-06 04:41:22','管理账号8','123456','管理姓名8','男',8,'13823888888','upload/shequguanliyuan_touxiang8.jpg');
/*!40000 ALTER TABLE `shequguanliyuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `syslog`
--

DROP TABLE IF EXISTS `syslog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `syslog` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `operation` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户操作',
  `method` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请求方法',
  `params` longtext COLLATE utf8mb4_unicode_ci COMMENT '请求参数',
  `time` bigint(20) DEFAULT NULL COMMENT '请求时长(毫秒)',
  `ip` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'IP地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `syslog`
--

LOCK TABLES `syslog` WRITE;
/*!40000 ALTER TABLE `syslog` DISABLE KEYS */;
/*!40000 ALTER TABLE `syslog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(200) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,12,'管理账号2','shequguanliyuan','社区管理员','k3ol1f14j0xp0zs79r6mozmuga9b1dee','2025-05-06 04:46:17','2025-05-06 05:46:18');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tongzhixinxi`
--

DROP TABLE IF EXISTS `tongzhixinxi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tongzhixinxi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `biaoti` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '标题',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业账号',
  `tongzhishijian` datetime DEFAULT NULL COMMENT '通知时间',
  `tongzhineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '通知内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知信息';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tongzhixinxi`
--

LOCK TABLES `tongzhixinxi` WRITE;
/*!40000 ALTER TABLE `tongzhixinxi` DISABLE KEYS */;
INSERT INTO `tongzhixinxi` VALUES (1,'2025-05-06 04:41:23','标题1','账号1','姓名1','企业账号1','2025-05-06 12:41:23','通知内容1'),(2,'2025-05-06 04:41:23','标题2','账号2','姓名2','企业账号2','2025-05-06 12:41:23','通知内容2'),(3,'2025-05-06 04:41:23','标题3','账号3','姓名3','企业账号3','2025-05-06 12:41:23','通知内容3'),(4,'2025-05-06 04:41:23','标题4','账号4','姓名4','企业账号4','2025-05-06 12:41:23','通知内容4'),(5,'2025-05-06 04:41:23','标题5','账号5','姓名5','企业账号5','2025-05-06 12:41:23','通知内容5'),(6,'2025-05-06 04:41:23','标题6','账号6','姓名6','企业账号6','2025-05-06 12:41:23','通知内容6'),(7,'2025-05-06 04:41:23','标题7','账号7','姓名7','企业账号7','2025-05-06 12:41:23','通知内容7'),(8,'2025-05-06 04:41:23','标题8','账号8','姓名8','企业账号8','2025-05-06 12:41:23','通知内容8');
/*!40000 ALTER TABLE `tongzhixinxi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tousufankui`
--

DROP TABLE IF EXISTS `tousufankui`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `tousufankui` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `tousubianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '投诉编号',
  `biaoti` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `tousuneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '投诉内容',
  `tousushijian` datetime DEFAULT NULL COMMENT '投诉时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `shoujihaoma` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号码',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业账号',
  `qiyemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业名称',
  `chulizhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '处理状态',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `tousubianhao` (`tousubianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='投诉反馈';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tousufankui`
--

LOCK TABLES `tousufankui` WRITE;
/*!40000 ALTER TABLE `tousufankui` DISABLE KEYS */;
INSERT INTO `tousufankui` VALUES (1,'2025-05-06 04:41:23','1111111111','标题1','投诉内容1','2025-05-06 12:41:23','账号1','姓名1','手机号码1','企业账号1','企业名称1','已处理','是',''),(2,'2025-05-06 04:41:23','2222222222','标题2','投诉内容2','2025-05-06 12:41:23','账号2','姓名2','手机号码2','企业账号2','企业名称2','已处理','是',''),(3,'2025-05-06 04:41:23','3333333333','标题3','投诉内容3','2025-05-06 12:41:23','账号3','姓名3','手机号码3','企业账号3','企业名称3','已处理','是',''),(4,'2025-05-06 04:41:23','4444444444','标题4','投诉内容4','2025-05-06 12:41:23','账号4','姓名4','手机号码4','企业账号4','企业名称4','已处理','是',''),(5,'2025-05-06 04:41:23','5555555555','标题5','投诉内容5','2025-05-06 12:41:23','账号5','姓名5','手机号码5','企业账号5','企业名称5','已处理','是',''),(6,'2025-05-06 04:41:23','6666666666','标题6','投诉内容6','2025-05-06 12:41:23','账号6','姓名6','手机号码6','企业账号6','企业名称6','已处理','是',''),(7,'2025-05-06 04:41:23','7777777777','标题7','投诉内容7','2025-05-06 12:41:23','账号7','姓名7','手机号码7','企业账号7','企业名称7','已处理','是',''),(8,'2025-05-06 04:41:23','8888888888','标题8','投诉内容8','2025-05-06 12:41:23','账号8','姓名8','手机号码8','企业账号8','企业名称8','已处理','是','');
/*!40000 ALTER TABLE `tousufankui` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `password` varchar(100) NOT NULL COMMENT '密码',
  `image` varchar(200) DEFAULT NULL COMMENT '头像',
  `role` varchar(100) DEFAULT '管理员' COMMENT '角色',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COMMENT='管理员表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'admin','admin','upload/image1.jpg','管理员','2025-05-06 04:41:23');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `wugongrenyuan`
--

DROP TABLE IF EXISTS `wugongrenyuan`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `wugongrenyuan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '账号',
  `mima` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '姓名',
  `xingbie` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `shenfenzhenghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '身份证号',
  `shoujihaoma` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号码',
  `huji` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '户籍',
  `minzu` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '民族',
  `nianling` int(11) DEFAULT NULL COMMENT '年龄',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '企业账号',
  `qiyemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业名称',
  `jinjilianxiren` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '紧急联系人',
  `touxiang` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `zhanghao` (`zhanghao`)
) ENGINE=InnoDB AUTO_INCREMENT=39 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='务工人员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `wugongrenyuan`
--

LOCK TABLES `wugongrenyuan` WRITE;
/*!40000 ALTER TABLE `wugongrenyuan` DISABLE KEYS */;
INSERT INTO `wugongrenyuan` VALUES (31,'2025-05-06 04:41:22','账号1','123456','姓名1','男','440300199101010001','13823888881','户籍1','民族1',1,'企业账号1','企业名称1','紧急联系人1','upload/wugongrenyuan_touxiang1.jpg','是',''),(32,'2025-05-06 04:41:22','账号2','123456','姓名2','男','440300199202020002','13823888882','户籍2','民族2',2,'企业账号2','企业名称2','紧急联系人2','upload/wugongrenyuan_touxiang2.jpg','是',''),(33,'2025-05-06 04:41:22','账号3','123456','姓名3','男','440300199303030003','13823888883','户籍3','民族3',3,'企业账号3','企业名称3','紧急联系人3','upload/wugongrenyuan_touxiang3.jpg','是',''),(34,'2025-05-06 04:41:22','账号4','123456','姓名4','男','440300199404040004','13823888884','户籍4','民族4',4,'企业账号4','企业名称4','紧急联系人4','upload/wugongrenyuan_touxiang4.jpg','是',''),(35,'2025-05-06 04:41:22','账号5','123456','姓名5','男','440300199505050005','13823888885','户籍5','民族5',5,'企业账号5','企业名称5','紧急联系人5','upload/wugongrenyuan_touxiang5.jpg','是',''),(36,'2025-05-06 04:41:23','账号6','123456','姓名6','男','440300199606060006','13823888886','户籍6','民族6',6,'企业账号6','企业名称6','紧急联系人6','upload/wugongrenyuan_touxiang6.jpg','是',''),(37,'2025-05-06 04:41:23','账号7','123456','姓名7','男','440300199707070007','13823888887','户籍7','民族7',7,'企业账号7','企业名称7','紧急联系人7','upload/wugongrenyuan_touxiang7.jpg','是',''),(38,'2025-05-06 04:41:23','账号8','123456','姓名8','男','440300199808080008','13823888888','户籍8','民族8',8,'企业账号8','企业名称8','紧急联系人8','upload/wugongrenyuan_touxiang8.jpg','是','');
/*!40000 ALTER TABLE `wugongrenyuan` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xiezuojilu`
--

DROP TABLE IF EXISTS `xiezuojilu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xiezuojilu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhengcemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '政策名称',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业账号',
  `qiyemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业名称',
  `lianxifangshi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  `zhixingshijian` datetime DEFAULT NULL COMMENT '执行时间',
  `fankuibaogao` longtext COLLATE utf8mb4_unicode_ci COMMENT '反馈报告',
  `zhixingneirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '执行内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='协作记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xiezuojilu`
--

LOCK TABLES `xiezuojilu` WRITE;
/*!40000 ALTER TABLE `xiezuojilu` DISABLE KEYS */;
INSERT INTO `xiezuojilu` VALUES (1,'2025-05-06 04:41:23','政策名称1','企业账号1','企业名称1','联系方式1','2025-05-06 12:41:23','','执行内容1'),(2,'2025-05-06 04:41:23','政策名称2','企业账号2','企业名称2','联系方式2','2025-05-06 12:41:23','','执行内容2'),(3,'2025-05-06 04:41:23','政策名称3','企业账号3','企业名称3','联系方式3','2025-05-06 12:41:23','','执行内容3'),(4,'2025-05-06 04:41:23','政策名称4','企业账号4','企业名称4','联系方式4','2025-05-06 12:41:23','','执行内容4'),(5,'2025-05-06 04:41:23','政策名称5','企业账号5','企业名称5','联系方式5','2025-05-06 12:41:23','','执行内容5'),(6,'2025-05-06 04:41:23','政策名称6','企业账号6','企业名称6','联系方式6','2025-05-06 12:41:23','','执行内容6'),(7,'2025-05-06 04:41:23','政策名称7','企业账号7','企业名称7','联系方式7','2025-05-06 12:41:23','','执行内容7'),(8,'2025-05-06 04:41:23','政策名称8','企业账号8','企业名称8','联系方式8','2025-05-06 12:41:23','','执行内容8');
/*!40000 ALTER TABLE `xiezuojilu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `xiugaishenqing`
--

DROP TABLE IF EXISTS `xiugaishenqing`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `xiugaishenqing` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `shenqingbianhao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '申请编号',
  `xiugaineirong` longtext COLLATE utf8mb4_unicode_ci COMMENT '修改内容',
  `shenqingshijian` datetime DEFAULT NULL COMMENT '申请时间',
  `zhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '姓名',
  `shoujihaoma` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号码',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业账号',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shenqingbianhao` (`shenqingbianhao`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='修改申请';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `xiugaishenqing`
--

LOCK TABLES `xiugaishenqing` WRITE;
/*!40000 ALTER TABLE `xiugaishenqing` DISABLE KEYS */;
INSERT INTO `xiugaishenqing` VALUES (1,'2025-05-06 04:41:23','1111111111','修改内容1','2025-05-06 12:41:23','账号1','姓名1','手机号码1','企业账号1','是',''),(2,'2025-05-06 04:41:23','2222222222','修改内容2','2025-05-06 12:41:23','账号2','姓名2','手机号码2','企业账号2','是',''),(3,'2025-05-06 04:41:23','3333333333','修改内容3','2025-05-06 12:41:23','账号3','姓名3','手机号码3','企业账号3','是',''),(4,'2025-05-06 04:41:23','4444444444','修改内容4','2025-05-06 12:41:23','账号4','姓名4','手机号码4','企业账号4','是',''),(5,'2025-05-06 04:41:23','5555555555','修改内容5','2025-05-06 12:41:23','账号5','姓名5','手机号码5','企业账号5','是',''),(6,'2025-05-06 04:41:23','6666666666','修改内容6','2025-05-06 12:41:23','账号6','姓名6','手机号码6','企业账号6','是',''),(7,'2025-05-06 04:41:23','7777777777','修改内容7','2025-05-06 12:41:23','账号7','姓名7','手机号码7','企业账号7','是',''),(8,'2025-05-06 04:41:23','8888888888','修改内容8','2025-05-06 12:41:23','账号8','姓名8','手机号码8','企业账号8','是','');
/*!40000 ALTER TABLE `xiugaishenqing` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `zhengcetongzhi`
--

DROP TABLE IF EXISTS `zhengcetongzhi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `zhengcetongzhi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `zhengcemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '政策名称',
  `zhengceyaoqiu` longtext COLLATE utf8mb4_unicode_ci COMMENT '政策要求',
  `fabushijian` datetime DEFAULT NULL COMMENT '发布时间',
  `zhixingzhuangtai` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '执行状态',
  `qiyezhanghao` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '企业账号',
  `qiyemingcheng` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '企业名称',
  `lianxifangshi` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系方式',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='政策通知';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `zhengcetongzhi`
--

LOCK TABLES `zhengcetongzhi` WRITE;
/*!40000 ALTER TABLE `zhengcetongzhi` DISABLE KEYS */;
INSERT INTO `zhengcetongzhi` VALUES (1,'2025-05-06 04:41:23','政策名称1','政策要求1','2025-05-06 12:41:23','已执行','企业账号1','企业名称1','联系方式1'),(2,'2025-05-06 04:41:23','政策名称2','政策要求2','2025-05-06 12:41:23','已执行','企业账号2','企业名称2','联系方式2'),(3,'2025-05-06 04:41:23','政策名称3','政策要求3','2025-05-06 12:41:23','已执行','企业账号3','企业名称3','联系方式3'),(4,'2025-05-06 04:41:23','政策名称4','政策要求4','2025-05-06 12:41:23','已执行','企业账号4','企业名称4','联系方式4'),(5,'2025-05-06 04:41:23','政策名称5','政策要求5','2025-05-06 12:41:23','已执行','企业账号5','企业名称5','联系方式5'),(6,'2025-05-06 04:41:23','政策名称6','政策要求6','2025-05-06 12:41:23','已执行','企业账号6','企业名称6','联系方式6'),(7,'2025-05-06 04:41:23','政策名称7','政策要求7','2025-05-06 12:41:23','已执行','企业账号7','企业名称7','联系方式7'),(8,'2025-05-06 04:41:23','政策名称8','政策要求8','2025-05-06 12:41:23','已执行','企业账号8','企业名称8','联系方式8');
/*!40000 ALTER TABLE `zhengcetongzhi` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-07 11:17:55
