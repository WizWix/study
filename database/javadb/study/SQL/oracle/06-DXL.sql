A-- #### Run as javalink ####
CLEAR SCREEN;

-- DDL: 데이터 정의어 Data Define Language
--      CREATE, DROP 등
-- DML: 데이터 조작어 Data Manipulation Language
--      SELECT, INSERT, UPDATE, DELETE 등
-- DCL: 데이터 제어어 Data Control Language
--      GRANT, REVOKE 등

-- CREATE TABLE: 테이블 생성
CREATE TABLE TEMP01 (
  ENO   NUMBER PRIMARY KEY,
  ENAME VARCHAR2 (20),
  SAL   NUMBER
);

CREATE TABLE TEMP02
  AS
    SELECT
      *
    FROM
      E_EMP;

CREATE TABLE TEMP03
  AS
    SELECT
      E.EMPLOYEE_ID EID,
      E.FULL_NAME   ENAME
    FROM
      E_EMP E;

CREATE TABLE TEMP04
  AS
    SELECT
      E.EMPLOYEE_ID EID,
      E.FULL_NAME   ENAME
    FROM
      E_EMP E
    WHERE
      E.DEPARTMENT_ID = 50;

CREATE TABLE TEMP05
  AS
    SELECT
      *
    FROM
      E_EMP
    WHERE
      1 = 0; -- 데이터 복사 안 함

-- ALTER TABLE: 테이블 변경
-- - ADD COLUMN
-- - MODIFY COLUMN
--     - 해당 열에 데이터 존재: 미호환 타입으로 변경 불가, 크기 확대만 가능
--     - 해당 열에 데이터 부존재: 타입 및 크기 변경 가능
-- - DROP COLUMN
ALTER TABLE TEMP01 ADD (
  JID VARCHAR2 (20)
);

ALTER TABLE TEMP01 ADD (
  DMGR VARCHAR2 (20)
);

ALTER TABLE TEMP01 MODIFY (
  DMGR VARCHAR2 (10)
);

ALTER TABLE TEMP01 MODIFY (
  DMGR NUMBER
);

ALTER TABLE TEMP01 DROP COLUMN DMGR;

-- DROP TABLE: 테이블 삭제
DROP TABLE TEMP01;

DROP TABLE TEMP02;

DROP TABLE TEMP03;

DROP TABLE TEMP04;

DROP TABLE TEMP05;

-- TRUNCATE TABLE: 테이블 내 모든 데이터 삭제 (구조만 남김)
TRUNCATE TABLE TEMP01;

TRUNCATE TABLE TEMP03;

-- DD: 데이터 사전 (Data Dictionary)
--     DB에서 자원을 효율적으로 관리하기 위해 생성한 시스템 테이블
--     - DBA_*: DB 관리자만 접근 가능
--     - ALL_*: 자신 계정에서 사용
--     - USER_*: 자신 계정에서 조회

-- DBA_*
-- #### Run as sys ####
SELECT
  OWNER,
  TABLE_NAME
FROM
  DBA_TABLES;

SELECT
  *
FROM
  DBA_USERS;

-- ALL_*
-- #### Run as javalink ####
SELECT
  OWNER,
  TABLE_NAME
FROM
  ALL_TABLES
ORDER BY
  OWNER;

-- USER_*
SELECT
  *
FROM
  USER_TABLES
ORDER BY
  TABLE_NAME;

SHOW USER;
