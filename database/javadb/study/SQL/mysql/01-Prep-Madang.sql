DROP TABLE IF EXISTS `madang`.`user`;

CREATE TABLE madang.user (
  `id` INT PRIMARY KEY,
  `name` VARCHAR(45),
  `password` VARCHAR(45),
  `age` TINYINT UNSIGNED,
  `address` VARCHAR(45)
);
