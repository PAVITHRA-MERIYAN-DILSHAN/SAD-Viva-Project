-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Server version:               8.0.36 - MySQL Community Server - GPL
-- Server OS:                    Win64
-- HeidiSQL Version:             12.10.0.7000
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

-- Dumping structure for table filmdark.admin
CREATE TABLE IF NOT EXISTS `admin` (
  `id` int NOT NULL AUTO_INCREMENT,
  `user` varchar(100) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `password` varchar(15) NOT NULL,
  `status_id` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_admin_status1_idx` (`status_id`),
  CONSTRAINT `fk_admin_status1` FOREIGN KEY (`status_id`) REFERENCES `status` (`status_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.admin: ~1 rows (approximately)
INSERT INTO `admin` (`id`, `user`, `password`, `status_id`) VALUES
	(1, 'filmdark', 'Fd@12', 1);

-- Dumping structure for table filmdark.brand
CREATE TABLE IF NOT EXISTS `brand` (
  `brand_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  PRIMARY KEY (`brand_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.brand: ~0 rows (approximately)

-- Dumping structure for table filmdark.category
CREATE TABLE IF NOT EXISTS `category` (
  `category_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  PRIMARY KEY (`category_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.category: ~0 rows (approximately)

-- Dumping structure for table filmdark.customers
CREATE TABLE IF NOT EXISTS `customers` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `mobile` varchar(15) NOT NULL,
  `film_name` varchar(100) NOT NULL,
  `show_time` varchar(50) NOT NULL,
  `gender` varchar(10) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.customers: ~2 rows (approximately)
INSERT INTO `customers` (`id`, `name`, `mobile`, `film_name`, `show_time`, `gender`) VALUES
	(1, 'Sahan', '0761234123', 'Marco', 'Night Show', 'Male'),
	(2, 'Nimali', '0782345543', 'L2', 'Evening Show', 'Female'),
	(3, 'amal', '0781234567', 'l2', 'Night Show', 'Male'),
	(4, 'Kasun', '0785643212', 'TS', 'Night Show', 'Male');

-- Dumping structure for table filmdark.gender
CREATE TABLE IF NOT EXISTS `gender` (
  `gender_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(15) NOT NULL,
  PRIMARY KEY (`gender_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.gender: ~0 rows (approximately)

-- Dumping structure for table filmdark.movies
CREATE TABLE IF NOT EXISTS `movies` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `time_size` varchar(50) DEFAULT NULL,
  `movie_type` varchar(100) DEFAULT NULL,
  `day_sow` date DEFAULT NULL,
  `price` decimal(10,2) DEFAULT NULL,
  `description` text,
  `image` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_name` (`name`),
  KEY `idx_day_sow` (`day_sow`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.movies: ~4 rows (approximately)
INSERT INTO `movies` (`id`, `name`, `time_size`, `movie_type`, `day_sow`, `price`, `description`, `image`) VALUES
	(11, 'Avatar', '2h', 'Cartoon', '0205-07-12', 340.00, 'good typ of this movie are action and romance mixing', 'C:\\Users\\MSI\\Downloads\\marco.jpg'),
	(15, 'Spiser-Man04 : Marvel\'s', '196 min', ' Adventurei', '2025-06-07', 495.00, 'Peter Parker  college life ', 'C:\\Users\\MSI\\OneDrive\\Pictures\\download img\\spiderman.jpeg');

-- Dumping structure for table filmdark.payment_type
CREATE TABLE IF NOT EXISTS `payment_type` (
  `payment_type_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  PRIMARY KEY (`payment_type_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.payment_type: ~0 rows (approximately)

-- Dumping structure for table filmdark.product
CREATE TABLE IF NOT EXISTS `product` (
  `product_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `description` tinytext NOT NULL,
  `product` varchar(45) NOT NULL,
  `product_sku` varchar(45) NOT NULL,
  `category_id` int NOT NULL,
  `gender_id` int NOT NULL,
  `brand_id` int NOT NULL,
  `status_id` int NOT NULL,
  PRIMARY KEY (`product_id`),
  KEY `fk_product_cateogry_idx` (`category_id`),
  KEY `fk_product_gender1_idx` (`gender_id`),
  KEY `fk_product_brand1_idx` (`brand_id`),
  KEY `fk_product_status1_idx` (`status_id`),
  CONSTRAINT `fk_product_brand1` FOREIGN KEY (`brand_id`) REFERENCES `brand` (`brand_id`),
  CONSTRAINT `fk_product_cateogry` FOREIGN KEY (`category_id`) REFERENCES `category` (`category_id`),
  CONSTRAINT `fk_product_gender1` FOREIGN KEY (`gender_id`) REFERENCES `gender` (`gender_id`),
  CONSTRAINT `fk_product_status1` FOREIGN KEY (`status_id`) REFERENCES `status` (`status_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.product: ~0 rows (approximately)

-- Dumping structure for table filmdark.product_image
CREATE TABLE IF NOT EXISTS `product_image` (
  `product_image_id` int NOT NULL AUTO_INCREMENT,
  `path` varchar(200) NOT NULL,
  `product_id` int NOT NULL,
  PRIMARY KEY (`product_image_id`),
  KEY `fk_product_image_product1_idx` (`product_id`),
  CONSTRAINT `fk_product_image_product1` FOREIGN KEY (`product_id`) REFERENCES `product` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.product_image: ~0 rows (approximately)

-- Dumping structure for table filmdark.product_variant
CREATE TABLE IF NOT EXISTS `product_variant` (
  `variant_id` int NOT NULL AUTO_INCREMENT,
  `size` varchar(45) NOT NULL,
  `color` varchar(45) NOT NULL,
  `variant_sku` varchar(45) NOT NULL,
  PRIMARY KEY (`variant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.product_variant: ~0 rows (approximately)

-- Dumping structure for table filmdark.status
CREATE TABLE IF NOT EXISTS `status` (
  `status_id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(45) NOT NULL,
  PRIMARY KEY (`status_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.status: ~2 rows (approximately)
INSERT INTO `status` (`status_id`, `name`) VALUES
	(1, 'Available'),
	(2, 'Notavailable');

-- Dumping structure for table filmdark.stock
CREATE TABLE IF NOT EXISTS `stock` (
  `bracode` varchar(50) NOT NULL,
  `qunantity` int NOT NULL,
  `reorder_level` int NOT NULL,
  `buying_price` double NOT NULL,
  `selling_price` double NOT NULL,
  `updated_date` datetime NOT NULL,
  `product_id` int NOT NULL,
  `variant_id` int NOT NULL,
  `supplier_id` int NOT NULL,
  PRIMARY KEY (`bracode`),
  KEY `fk_stock_product1_idx` (`product_id`),
  KEY `fk_stock_product_variant1_idx` (`variant_id`),
  KEY `fk_stock_supplier1_idx` (`supplier_id`),
  CONSTRAINT `fk_stock_product1` FOREIGN KEY (`product_id`) REFERENCES `product` (`product_id`),
  CONSTRAINT `fk_stock_product_variant1` FOREIGN KEY (`variant_id`) REFERENCES `product_variant` (`variant_id`),
  CONSTRAINT `fk_stock_supplier1` FOREIGN KEY (`supplier_id`) REFERENCES `supplier` (`supplier_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.stock: ~0 rows (approximately)

-- Dumping structure for table filmdark.supplier
CREATE TABLE IF NOT EXISTS `supplier` (
  `supplier_id` int NOT NULL AUTO_INCREMENT,
  `first_name` varchar(45) NOT NULL,
  `last_name` varchar(45) NOT NULL,
  `email` varchar(100) NOT NULL,
  `mobile_one` varchar(10) NOT NULL,
  `mobile_two` varchar(10) DEFAULT NULL,
  `company` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`supplier_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3;

-- Dumping data for table filmdark.supplier: ~0 rows (approximately)

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
