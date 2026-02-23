-- #### Run as javalink ####
CLEAR SCREEN;

-- SubQuery: 특정 테이블 검색 결과를 다른 테이블에 전달해 새로운 검색 수행.
-- 단일행 SQ: 부속 질의(SubQuery) 결과가 하나의 행일 경우. 비교 연산자 사용 가능.
-- 다중행 SQ: 부속 질의(SubQuery) 결과가 하나 이상의 행일 경우.
--           - IN: 주 질의(MainQuery)의 비교 조건 중 부속 질의(SubQuery)의 반환 값과 하나라도 일치하면 참
--           - ANY, SOME: 주 질의(MainQuery)의 비교 조건 중 부속 질의(SubQuery)의 반환 값의 최소값보다 크면 참
--           - ALL: 주 질의(MainQuery)의 비교 조건 중 부속 질의(SubQuery)의 반환 값과 모두 일치하면 참
--           - EXISTS: 주 질의(MainQuery)의 비교 조건 중 부속 질의(SubQuery)의 반환 값과 중 일치하는 값이 하나라도 존재하면 참
--                     IN과 비슷하지만 참인 결과가 하나라도 나오면 곧바로 반환함
--
-- 단일행 SQ
SELECT
  DEPARTMENT_NAME
FROM
  E_DEP
WHERE
  DEPARTMENT_ID = (
    SELECT
      DEPARTMENT_ID
    FROM
      E_EMP
    WHERE
      FULL_NAME = 'Neena Kochhar'
  );

SELECT
  FULL_NAME,
  JOB_ID
FROM
  E_EMP
WHERE
  JOB_ID = (
    SELECT
      JOB_ID
    FROM
      E_EMP
    WHERE
      FULL_NAME = 'James Marlow'
  )
ORDER BY
  FULL_NAME;

SELECT
  FULL_NAME,
  SALARY
FROM
  E_EMP
WHERE
  SALARY > (
    SELECT
      SALARY
    FROM
      E_EMP
    WHERE
      FULL_NAME = 'Peter Tucker'
  )
ORDER BY
  SALARY;

SELECT
  E.FULL_NAME,
  E.SALARY,
  A.AVG
FROM
       E_EMP E
  CROSS JOIN (
    SELECT
      ROUND (
        AVG (SALARY),
        2
      ) AS AVG
    FROM
      E_EMP
  ) A
WHERE
  E.SALARY > A.AVG;-- 다중행 SQ

-- IN
SELECT
  FULL_NAME,
  SALARY,
  DEPARTMENT_ID
FROM
  E_EMP
WHERE
  DEPARTMENT_ID IN (
    SELECT DISTINCT
      DEPARTMENT_ID
    FROM
      E_EMP
    WHERE
      SALARY > 10000
  )
ORDER BY
  DEPARTMENT_ID,
  SALARY DESC;

SELECT
  FULL_NAME,
  SALARY,
  DEPARTMENT_ID
FROM
  E_EMP
WHERE
  SALARY IN (
    SELECT
      MAX (SALARY)
    FROM
      E_EMP
    GROUP BY
      DEPARTMENT_ID
  )
ORDER BY
  DEPARTMENT_ID;

-- ALL
SELECT
  MAX (SALARY)
FROM
  E_EMP
GROUP BY
  DEPARTMENT_ID
HAVING (DEPARTMENT_ID = 30);

SELECT
  FULL_NAME,
  SALARY,
  DEPARTMENT_ID
FROM
  E_EMP
WHERE
  SALARY > (
    SELECT
      MAX (SALARY)
    FROM
      E_EMP
    GROUP BY
      DEPARTMENT_ID
    HAVING (DEPARTMENT_ID = 30)
  )
ORDER BY
  DEPARTMENT_ID,
  SALARY;

SELECT
  FULL_NAME,
  SALARY,
  DEPARTMENT_ID
FROM
  E_EMP
WHERE
  SALARY > ALL (
    SELECT
      SALARY
    FROM
      E_EMP
    WHERE
      DEPARTMENT_ID = 30
  )
ORDER BY
  DEPARTMENT_ID,
  SALARY;

-- ANY, SOME
SELECT
  MIN (SALARY)
FROM
  E_EMP
GROUP BY
  DEPARTMENT_ID
HAVING (DEPARTMENT_ID = 30);

SELECT
  FULL_NAME,
  SALARY,
  DEPARTMENT_ID
FROM
  E_EMP
WHERE
  SALARY > ANY (
    SELECT
      SALARY
    FROM
      E_EMP
    WHERE
      DEPARTMENT_ID = 30
  )
ORDER BY
  DEPARTMENT_ID,
  SALARY;

-- EXISTS
SELECT
  *
FROM
       MADANG.ORDERS
  INNER JOIN MADANG.CUSTOMER USING (CUSTOMERID);

SELECT
  NAME,
  ADDRESS
FROM
  MADANG.CUSTOMER C
WHERE
  EXISTS (
    SELECT
      *
    FROM
      MADANG.ORDERS O
    WHERE
      O.CUSTOMERID = C.CUSTOMERID
  );