create table if not exists springboot.sc04_product
(
  id    int auto_increment primary key,
  name  varchar(50) not null,
  price int
);
--
insert ignore into springboot.sc04_product (id, name, price)
values (1, 'Apple Phone Xs', 1300000);
--
insert ignore into springboot.sc04_product (id, name, price)
values (2, 'Galaxy Note 9', 1200000);
--
insert ignore into springboot.sc04_product (id, name, price)
values (3, 'Google Pixel Phone', 1100000);
--
insert ignore into springboot.sc04_product (id, name, price)
values (4, 'LG G30', 1230000);
--
