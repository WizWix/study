-- 01: 다음과 같은 속성을 가진 NewBook 테이블을 생성하시오
--     정수형은 NUMBER를 시용하고 문자형은 가변형 문자 타입인 VARCHAR2를 시용
--     - bookid(도서번호) - NUMBER
--     - bookname(도서이름) - VARCHAR2(20)
--     - publisher(출판사) - VARCHAR2(20)
--     - price(가격) - NUMBER
CREATE TABLE T_NEWBOOK (
  BOOKID    NUMBER,
  BOOKNAME  VARCHAR2 (20),
  PUBLISHER VARCHAR2 (20),
  PRICE     NUMBER
);
-- 02: 다음과 같은 속성을 가진 NewCustomer 테이블을 생성하시오
--     - custid(고객번호) - NUMBER, 기본키
--     - name(이름) - VARCHAR2(40)
--     - address(주소) - VARCHAR2(40)
--     - phone(전화번호 - VARCHAR2(30)
CREATE TABLE T_NEWCUSTOMER (
  CUSTID  NUMBER PRIMARY KEY,
  NAME    VARCHAR2 (40),
  ADDRESS VARCHAR2 (40),
  PHONE   VARCHAR2 (30)
);
-- 03: 다음과 같은 속성을 가진 NewOrders 테이블을 생성하시오
--     - orderid(주문번호) – NUMBER, 기본키
--     - custid(고객번호) – NUMBER, NOT NULL 제약조건. 외래키(NewCustomer.custid, 연쇄삭제)
--     - bookid(도서번호) – NUMBER, NOT NULL 제약조건
--     - saleprice(판매가격) - NUMBER
--     - orderdate(판매일자) - DATE
CREATE TABLE T_NEWORDERS (
  ORDERID   NUMBER PRIMARY KEY,
  CUSTID    NUMBER NOT NULL
    REFERENCES T_NEWCUSTOMER (CUSTID)
      ON DELETE CASCADE,
  BOOKID    NUMBER NOT NULL,
  SALEPRICE NUMBER,
  ORDERDATE DATE
);
-- 04: NewBook 테이블에 VARCHAR2(13)의 자료형을 가진 'isbn' 속성을 추가하시오
ALTER TABLE T_NEWBOOK ADD (
  ISBN VARCHAR2 (13)
);
-- 05: NewBook 테이블의 isbn 속성의 데이터 타입을 NUMBER형으로 변경하시오
ALTER TABLE T_NEWBOOK MODIFY (
  ISBN NUMBER
);
-- 06: NewBook 테이블의 isbn 속성을 삭제하시오
ALTER TABLE T_NEWBOOK DROP COLUMN ISBN;
-- 07: NewBook 테이블의 bookid 속성에 NOTNULL 제약조건을 적용하시오
ALTER TABLE T_NEWBOOK MODIFY (
  BOOKID NOT NULL
);
-- 08: NewBook 테이블의 bookid 속성을 기본키로 변경하시오
ALTER TABLE T_NEWBOOK ADD CONSTRAINT T_NEWBOOK_PK PRIMARY KEY (BOOKID);
-- 09: NewBook 테이블을 삭제하시오
DROP TABLE T_NEWBOOK;
-- 10: NewCustomer 테이블을 삭제하시오
--     만약 삭제가 거절 된다면 원인을 파악하고 관련된 테이블을 같이 삭제하시오
--     (NewOrders 테이블이 NewCustomer를 참조하고 있는 상태임)
DROP TABLE T_NEWCUSTOMER CASCADE CONSTRAINTS;
-- 11: Book 테이블에 새로운 도서 '스포츠 의학'을 삽입하시오
--     (스포츠 의학은 '한솔의학서적'에서 출간했으며, 가격은 90,000원이다)
EXEC DROPTABLE('JAVALINK.T_NEWBOOK');

CREATE TABLE JAVALINK.T_NEWBOOK
  AS
    SELECT
      BOOKID,
      BOOKNAME,
      PUBLISHER,
      PRICE
    FROM
      MADANG.BOOK;

ALTER TABLE JAVALINK.T_NEWBOOK ADD PRIMARY KEY (BOOKID);

INSERT INTO JAVALINK.T_NEWBOOK VALUES (11, '스포츠 의학 1', '한솔의학서적', 90000);
-- 12: Book 테이블에 새로운 도서 '스포츠 의학'을 삽입하시오
--     (스포츠 의학은 '한솔의학서적'에서 출간했으며,가격은 미정이다)
INSERT INTO JAVALINK.T_NEWBOOK VALUES (12, '스포츠 의학 2', '한솔의학서적', NULL);
-- 13: 수입도서 목록(Imported_book)을 Book 테이블에 모두 삽입하시오
INSERT INTO JAVALINK.T_NEWBOOK (
  BOOKID,
  BOOKNAME,
  PUBLISHER,
  PRICE
)
  SELECT
    BOOKID,
    BOOKNAME,
    PUBLISHER,
    PRICE
  FROM
    MADANG.IMPORTED_BOOK;
-- 14: Customer 테이블에서 고객번호가 5인 고객의 주소를 '대한민국 부산'으로 변경하시오
CREATE TABLE T_NEWCUSTOMER (
  CUSTID  NUMBER PRIMARY KEY,
  NAME    VARCHAR2 (40),
  ADDRESS VARCHAR2 (40),
  PHONE   VARCHAR2 (30)
);

INSERT INTO JAVALINK.T_NEWCUSTOMER (
  CUSTID,
  NAME,
  ADDRESS,
  PHONE
)
  SELECT
    CUSTOMERID,
    NAME,
    ADDRESS,
    PHONE
  FROM
    MADANG.CUSTOMER;

UPDATE JAVALINK.T_NEWCUSTOMER
SET
  ADDRESS = '대한민국 부산'
WHERE
  CUSTID = 5;
-- 15: Customer 테이블에서 박세리 고객의 주소를 김연아 고객의 주소로 변경하시오
UPDATE JAVALINK.T_NEWCUSTOMER
SET
  ADDRESS = (
    SELECT
      ADDRESS
    FROM
      JAVALINK.T_NEWCUSTOMER
    WHERE
      NAME = '김연아'
  )
WHERE
  NAME = '박세리';
-- 16: Customer 테이블에서 고객번호가 5인 고객을 삭제하시오
DELETE FROM JAVALINK.T_NEWCUSTOMER
WHERE
  CUSTID = 5;
-- 17: 모든 고객을 삭제하시오
TRUNCATE TABLE JAVALINK.T_NEWCUSTOMER;
-- XX: Cleanup
EXEC DROPTABLE('JAVALINK.T_NEWBOOK');
EXEC DROPTABLE('JAVALINK.T_NEWCUSTOMER');
EXEC DROPTABLE('JAVALINK.T_NEWORDERS');
CLEAR SCREEN;