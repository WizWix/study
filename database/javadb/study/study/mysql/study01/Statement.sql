DROP TABLE IF EXISTS `madang`.`book`;

CREATE TABLE `madang`.`book` (
  `id` VARCHAR(10) PRIMARY KEY,
  `name` VARCHAR(20),
  `price` INT
);

INSERT INTO `madang`.`book` VALUES ('aaaa', 'hong', 1000);
INSERT INTO `madang`.`book` VALUES ('bbbb', 'alphago', 2000);
INSERT INTO `madang`.`book` VALUES ('cccc', 'beta', 3000);
INSERT INTO `madang`.`book` VALUES ('dddd', 'fourth', 4000);
