/*
SQLyog Community v13.1.6 (64 bit)
MySQL - 5.7.9 : Database - cyberbullying
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`cyberbullying` /*!40100 DEFAULT CHARACTER SET latin1 */;

USE `cyberbullying`;

/*Table structure for table `comment` */

DROP TABLE IF EXISTS `comment`;

CREATE TABLE `comment` (
  `comment_id` int(20) NOT NULL AUTO_INCREMENT,
  `post_id` int(20) DEFAULT NULL,
  `user_id` int(20) DEFAULT NULL,
  `comment` varchar(50) DEFAULT NULL,
  `type` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`comment_id`)
) ENGINE=MyISAM AUTO_INCREMENT=13 DEFAULT CHARSET=latin1;

/*Data for the table `comment` */

insert  into `comment`(`comment_id`,`post_id`,`user_id`,`comment`,`type`) values 
(1,1,4,'bloody bich','normal'),
(2,1,4,'wish you a nice day ahead','normal'),
(3,1,4,'bloody bich','normal'),
(4,1,4,'bloody idiot','bullying'),
(5,1,4,'bloody bich','bullying'),
(6,1,4,'bloody shit','bullying'),
(7,2,3,'nice scooter','normal'),
(8,2,3,'the scenery is too good','normal'),
(9,2,3,'what a rubbish picture is this','normal'),
(10,2,3,'you asshole','bullying'),
(11,2,3,'bich','bullying'),
(12,2,3,'nice day','normal');

/*Table structure for table `complaint` */

DROP TABLE IF EXISTS `complaint`;

CREATE TABLE `complaint` (
  `complaint_id` int(20) NOT NULL AUTO_INCREMENT,
  `user_id` int(20) DEFAULT NULL,
  `complaint` varchar(100) COLLATE latin1_bin DEFAULT NULL,
  `reply` varchar(100) COLLATE latin1_bin DEFAULT NULL,
  `date` varchar(100) COLLATE latin1_bin DEFAULT NULL,
  PRIMARY KEY (`complaint_id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1 COLLATE=latin1_bin;

/*Data for the table `complaint` */

insert  into `complaint`(`complaint_id`,`user_id`,`complaint`,`reply`,`date`) values 
(1,1,'i need help resetting my password ','pending','2025-03-02'),
(2,4,'i cant log into my account it says incorrect but its correct ','pending','2025-03-02');

/*Table structure for table `cybercell` */

DROP TABLE IF EXISTS `cybercell`;

CREATE TABLE `cybercell` (
  `cybercell_id` int(20) NOT NULL AUTO_INCREMENT,
  `login_id` int(20) DEFAULT NULL,
  `name` varchar(50) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `phone` varchar(50) DEFAULT NULL,
  `reg_no` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`cybercell_id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `cybercell` */

insert  into `cybercell`(`cybercell_id`,`login_id`,`name`,`email`,`phone`,`reg_no`) values 
(1,2,'Manoj Abraham','Manojcybercell@gmail.com','9845634212','CY-2025-001'),
(2,3,'Rohith K P','Rohith@gmail.com','8923657812','CY-2025-002');

/*Table structure for table `login` */

DROP TABLE IF EXISTS `login`;

CREATE TABLE `login` (
  `login_id` int(50) NOT NULL AUTO_INCREMENT,
  `username` varchar(100) DEFAULT NULL,
  `password` varchar(50) DEFAULT NULL,
  `usertype` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`login_id`)
) ENGINE=MyISAM AUTO_INCREMENT=8 DEFAULT CHARSET=latin1;

/*Data for the table `login` */

insert  into `login`(`login_id`,`username`,`password`,`usertype`) values 
(1,'admin','admin','admin'),
(2,'Manojabraham','Manojcybercell@123','cybercell'),
(3,'Rohith','Rohithcybercell@123','cybercell'),
(4,'Annamaria','Anna@123','blocked'),
(5,'Noufirasiraj','Noufira@123','user'),
(6,'Gayathri','Gayathri@1233','user'),
(7,'Kiran','Kiran@122','blocked');

/*Table structure for table `notification` */

DROP TABLE IF EXISTS `notification`;

CREATE TABLE `notification` (
  `notification_id` int(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(50) DEFAULT NULL,
  `description` varchar(200) DEFAULT NULL,
  `date` varchar(200) DEFAULT NULL,
  `time` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`notification_id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `notification` */

insert  into `notification`(`notification_id`,`title`,`description`,`date`,`time`) values 
(1,' \"We’ve Made Some Improvements! \"','\"Bug fixes, speed boosts, and a smoother experience—just for you! Update your app now. \"','2025-03-02','10:18:37'),
(2,' \"Trending Now: Join the Fun! \"','\"Be part of the latest trend! Post your take on [#TrendingChallenge] and get featured!\"','2025-03-02','10:19:45');

/*Table structure for table `post` */

DROP TABLE IF EXISTS `post`;

CREATE TABLE `post` (
  `post_id` int(20) NOT NULL AUTO_INCREMENT,
  `user_id` int(20) DEFAULT NULL,
  `post` varchar(50) DEFAULT NULL,
  `path` varchar(1000) DEFAULT NULL,
  `date` varchar(1000) DEFAULT NULL,
  `time` varchar(11) DEFAULT NULL,
  PRIMARY KEY (`post_id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `post` */

insert  into `post`(`post_id`,`user_id`,`post`,`path`,`date`,`time`) values 
(1,1,'blooming with vibrant colors ','static/user_posts/d39ad3d3-7f2a-4974-9923-b8bc79fab51bimage.jpg','2025-03-02','10:12:04'),
(2,4,'golden wheels on a charming street','static/user_posts/7710cbb4-76db-42c3-b161-66ae8bb88a57image.jpg','2025-03-02','10:21:51');

/*Table structure for table `report` */

DROP TABLE IF EXISTS `report`;

CREATE TABLE `report` (
  `report_id` int(20) NOT NULL AUTO_INCREMENT,
  `user_id` int(20) DEFAULT NULL,
  `description` varchar(200) DEFAULT NULL,
  `reported_date` date DEFAULT NULL,
  `time` varchar(11) DEFAULT NULL,
  PRIMARY KEY (`report_id`)
) ENGINE=MyISAM AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

/*Data for the table `report` */

insert  into `report`(`report_id`,`user_id`,`description`,`reported_date`,`time`) values 
(1,1,'we need to make further actions against this user','2025-03-02','10:28:25');

/*Table structure for table `user` */

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
  `user_id` int(20) NOT NULL AUTO_INCREMENT,
  `login_id` int(50) DEFAULT NULL,
  `fname` varchar(100) DEFAULT NULL,
  `lname` varchar(100) DEFAULT NULL,
  `place` varchar(50) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `gender` varchar(10) DEFAULT NULL,
  `img` varchar(1000) DEFAULT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;

/*Data for the table `user` */

insert  into `user`(`user_id`,`login_id`,`fname`,`lname`,`place`,`phone`,`email`,`gender`,`img`) values 
(1,4,'Anna','maria','thrissur ','8943120875','Anna@gmail.com','Female','static/user_registration/5a47dd69-d684-414c-8d89-6d43c71ea5a3image.jpg'),
(2,5,'Noufira ','Siraj','Kochi','8453127845','noufirasiraj@gmail.com','Female','static/user_registration/e8eb96f8-2fbf-4d2a-b061-16931a23e142image.jpg'),
(3,6,'gayathri','subramanian','kottayam','9865320874','gayathri@gmail.com','Female','static/user_registration/6f221b91-8888-42d3-b759-85fcaea62325image.jpg'),
(4,7,'Kiran','kumar','idukki','8945632784','Kirankumar@gmail.com','Male','static/user_registration/30b839bb-3af2-4930-bb24-9daac9dce0edimage.jpg');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
