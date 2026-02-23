-- Oracle -> MySQL Migration of Madang
--
DROP TABLE IF EXISTS madang.s_order CASCADE;
DROP TABLE IF EXISTS madang.s_customer CASCADE;
DROP TABLE IF EXISTS madang.s_book CASCADE;
DROP TABLE IF EXISTS madang.s_publisher CASCADE;

-- 도서
CREATE TABLE madang.s_book (
  `id`      INT AUTO_INCREMENT PRIMARY KEY,
  `title`   VARCHAR(300) NULL,
  `pubname` VARCHAR(300) NOT NULL,
  `price`   INT NULL
);

-- 주문
CREATE TABLE madang.s_order (
  `id`        INT AUTO_INCREMENT PRIMARY KEY,
  `orderdate` DATE NULL,
  `custid`    INT NOT NULL,
  `bookid`    INT NOT NULL,
  `price`     INT NULL
);

-- 고객
CREATE TABLE madang.s_customer (
  `id`      INT AUTO_INCREMENT PRIMARY KEY,
  `name`    VARCHAR(300) NULL,
  `address` VARCHAR(300) NULL,
  `phone`   VARCHAR(300) NULL
);

-- 출판사
CREATE TABLE madang.s_publisher (
  `name`    VARCHAR(300) PRIMARY KEY,
  `manager` VARCHAR(300) NULL,
  `tel`     VARCHAR(300) NULL
);

--
ALTER TABLE madang.s_book ADD CONSTRAINT fk_book FOREIGN KEY (pubname) REFERENCES madang.s_publisher (name);
ALTER TABLE madang.s_order ADD CONSTRAINT fk_order_custid FOREIGN KEY (custid) REFERENCES madang.s_customer (id);
ALTER TABLE madang.s_order ADD CONSTRAINT fk_order_bookid FOREIGN KEY (bookid) REFERENCES madang.s_book (id);

--
--
--
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('굿스포츠', '굿스포츠_관리자', '000-0000-0000');
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('나무수', '나무수_관리자', '001-0001-0001');
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('대한미디어', '대한미디어_관리자', '020-0020-0020');
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('삼성당', '삼성당_관리자', '300-0300-0300');
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('이상미디어', '이상미디어_관리자', '004-4000-4000');
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('한솔의학서적', '한솔의학서적_관리자', '050-0005-0005');
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('Human Kinetics', 'HumanKinetics_관리자', '600-0060-0060');
INSERT INTO madang.s_publisher (name, manager, tel) VALUES ('Pearson', 'Pearson_관리자', '007-0700-0700');
--
INSERT INTO madang.s_customer (name, address, phone) VALUES ('박지성', '영국 맨체스터', '000-5000-0001');
INSERT INTO madang.s_customer (name, address, phone) VALUES ('김연아', '대한민국 서울', '000-6000-0001');
INSERT INTO madang.s_customer (name, address, phone) VALUES ('장미란', '대한민국 강원도', '000-7000-0001');
INSERT INTO madang.s_customer (name, address, phone) VALUES ('추신수', '미국 클리블랜드', '000-8000-0001');
INSERT INTO madang.s_customer (name, address, phone) VALUES ('박세리', '대한민국 대전', NULL);
INSERT INTO madang.s_customer (name, address, phone) VALUES ('홍길동', '대한민국 대구', NULL);
--
INSERT INTO madang.s_book (title, pubname, price) VALUES ('골프 바이블', '대한미디어', 35000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('스포츠 의학 1', '한솔의학서적', 90000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('스포츠 의학 2', '한솔의학서적', NULL);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('야구를 부탁해', '이상미디어', 13000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('야구의 추억', '이상미디어', 20000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('역도 단계별기술', '굿스포츠', 6000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('올림픽 이야기', '삼성당', 7500);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('축구아는 여자', '나무수', 13000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('축구의 역사', '굿스포츠', 7000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('축구의 이해', '대한미디어', 22000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('피겨 교본', '굿스포츠', 8000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('Olympic Champions', 'Pearson', 13000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('Soccer Skills', 'Human Kinetics', 15000);
INSERT INTO madang.s_book (title, pubname, price) VALUES ('Zen Golf', 'Pearson', 12000);
--
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/01', '%y/%m/%d'), 1, 1, 6000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/03', '%y/%m/%d'), 1, 3, 21000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/03', '%y/%m/%d'), 2, 5, 8000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/04', '%y/%m/%d'), 3, 6, 6000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/05', '%y/%m/%d'), 4, 7, 20000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/07', '%y/%m/%d'), 1, 2, 12000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/07', '%y/%m/%d'), 4, 8, 13000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/08', '%y/%m/%d'), 3, 10, 12000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/09', '%y/%m/%d'), 2, 10, 7000);
INSERT INTO madang.s_order (orderdate, custid, bookid, price) VALUES (STR_TO_DATE('14/07/10', '%y/%m/%d'), 3, 8, 13000);
--
