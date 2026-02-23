-- Login as Madang
CLEAR SCREEN;

-- 01: -78과 +78의 절대값을 구하시오
SELECT
  ABS (-78),
  ABS (+ 78)
FROM
  SYS.DUAL;
-- 02: 4.875를 소수 첫째 지리까지 반올림한 값을 구하시오
SELECT
  ROUND (4.875, 1)
FROM
  SYS.DUAL;
-- 03: 고객별 평균 주문 금액을 백원 단위로 반올림한 값을 구하시오
SELECT
  C.NAME,
  ROUND (AVG (O.SALEPRICE), -2) AS AVERAGE
FROM
       MADANG.CUSTOMER C
  JOIN MADANG.ORDERS O ON C.CUSTOMERID = O.CUSTOMERID
GROUP BY
  C.NAME;
-- 04: 도서제목에 야구가 포함된 도서를 농구로 변경한후 도서 목록을 보이시오
SELECT
  BOOKNAME,
  REPLACE (BOOKNAME, '야구', '농구') AS "NEWBOOKNAME",
  PUBLISHER
FROM
  MADANG.BOOK;
-- 05: 굿스포츠에서 출판한 도서의 제목과 제목의 글자수， 바이트수를 보이시오
SELECT
  BOOKNAME,
  PUBLISHER,
  LENGTH (BOOKNAME),
  LENGTHB (BOOKNAME)
FROM
  MADANG.BOOK
WHERE
  PUBLISHER = '굿스포츠';
-- 06: 마당서점의 고객 중에서 같은 성을 가진 시람이 몇 명이나 되는지 성별 인원 수를 구하시오
SELECT
  SUBSTR (NAME, 1, 1) AS FIRST_CHAR,
  COUNT (NAME)        AS NAME_COUNT
FROM
  MADANG.CUSTOMER
GROUP BY
  SUBSTR (NAME, 1, 1)
ORDER BY
  FIRST_CHAR;
-- 07: 마당서점은 주문일로부터 10일 후 매출을 확정한다. 각주문의 확정일자를 구하시오
SELECT
  ORDERID,
  TO_CHAR (ORDERDATE, 'YYYY/MM/DD')      AS "ORDER DATE",
  TO_CHAR (ORDERDATE + 10, 'YYYY/MM/DD') AS "CONFIRM DATE"
FROM
  MADANG.ORDERS;
-- 08: 마당서점이 2014년 7월 7일에 주문받은 도서의 주문번호, 주문일，고객번호, 도서번호를 모두 보이시오 단 주문일은 ‘yyyy-mm--dd 요일’ 형태로 표시한다.
SELECT
  ORDERID,
  TO_CHAR (ORDERDATE, 'YYYY/MM/DD DAY') AS "ORDER DATE",
  CUSTOMERID,
  BOOKID
FROM
  MADANG.ORDERS
WHERE
  TRUNC (ORDERDATE) = TO_DATE ('20140707', 'YYYYMMDD');
-- 09: DBMS 서버에 설정된 현재 날짜와 시간，요일을 확인 하시오
SELECT
  TO_CHAR (SYSDATE, 'YYYY/MM/DD') AS "DATE",
  TO_CHAR (SYSDATE, 'HH24:MI:SS') AS "TIME",
  TO_CHAR (SYSDATE, 'DAY')        AS "DAY"
FROM
  SYS.DUAL;
-- 10: 이름, 전화번호가 포함된 고객목록을 보이시오 단, 전화번호가 없는 고객은 ‘연락처없음’으로 표시 하시오
SELECT
  NAME,
  NVL (PHONE, '연락처없음')
FROM
  MADANG.CUSTOMER;
-- 11: 고객 목록에서 고객번호 이름. 전화번호를 앞의 두 영만보이시오
SELECT
  CUSTOMERID,
  NAME,
  PHONE
FROM
  MADANG.CUSTOMER
WHERE
  ROWNUM <= 2;