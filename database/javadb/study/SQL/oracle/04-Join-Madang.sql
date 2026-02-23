-- #### Run as Madang ####
CLEAR SCREEN;

-- JOIN: 1개 이상의 테이블에서 데이터 조회 / 1개 이상의 테이블이 나옴
-- SubQuery: 특정 테이블에서 검색한 결과를 다른 테이블에 전달, 새로운 검색 / 1개의 테이블이 나옴
SELECT
  ROWNUM,
  CUSTOMERID,
  NAME,
  PHONE
FROM
  (
    SELECT
      CUSTOMERID,
      NAME,
      PHONE
    FROM
      MADANG.CUSTOMER
    ORDER BY
      NAME
  )
WHERE
  ROWNUM <= 2;

SELECT
  SUM (SALEPRICE)
FROM
  MADANG.ORDERS
WHERE
  CUSTOMERID = (
    SELECT
      CUSTOMERID
    FROM
      CUSTOMER
    WHERE
      NAME = '박지성'
  );
