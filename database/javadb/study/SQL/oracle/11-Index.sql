-- #### Run as JAVALINK ####
CLEAR SCREEN;
--
-- Index: 차례, 찾아보기
--        SQL문의 처리 속도를 향상시키기 위해 열에 생성하는 객체
--        Primary Key, Unique, Foreign Key 제약 조건 생성 시 Index 자동 생성 X
--        인덱스 생성 시 열에 중복된 값이 있어도 생성 가능
--  - 장점:
--      - 검색 속도 및 성능 향상
--  - 단점:
--      - 인덱스 저장 공간 필요
--      - 인덱스 생성 및 변경 시 시간 필요 (트리 구조 생성 및 재구성)
--      - 데이터 변경이 자주 일어나는 열에 설정 시 성능 하락 (데이터 변경이 일어나지 않는 열에 인덱스 생성)
-- 인덱스 종류:
--   - 고유 인덱스(Unique Index): 유일한 값을 갖는 열에 대해 인덱스 설정
--   - 비고유 인덱스(Non-unique Index): 중복된 값을 갖는 열에 대해 인덱스 설정 (기본값)
SELECT
  INDEX_NAME,
  TABLE_NAME,
  COLUMN_NAME
FROM
  USER_IND_COLUMNS
WHERE
  TABLE_NAME IN ('E_CTR', 'E_DEP', 'E_EMP');

--

-- Index 비교: SubQuery를 통한 테이블 생성은 구조와 내용만 복사되며, 인덱스와 제약 조건은 복사되지 않음
EXEC DROPTABLE('JAVALINK.EMP_EX1');

CREATE TABLE EMP_EX1
  AS
    SELECT
      EMPLOYEE_ID,
      FULL_NAME,
      EMAIL,
      JOB_ID,
      SALARY,
      DEPARTMENT_ID
    FROM
      E_EMP;

SELECT
  INDEX_NAME,
  TABLE_NAME,
  COLUMN_NAME
FROM
  USER_IND_COLUMNS
WHERE
  TABLE_NAME IN ('E_EMP', 'EMP_EX1');
-- Index가 설정되지 않은 열 검색
-- EMP_EX1 데이터 중복 복사
INSERT INTO EMP_EX1
  SELECT
    EMPLOYEE_ID,
    FULL_NAME,
    EMAIL,
    JOB_ID,
    SALARY,
    DEPARTMENT_ID
  FROM
    E_EMP; -- 여러 번 실행
INSERT INTO EMP_EX1 (
  EMPLOYEE_ID,
  FULL_NAME,
  EMAIL,
  JOB_ID
) VALUES (99999, 'John Doe', 'aaaa@example.com', 9999);

SET TIMING ON;

SELECT DISTINCT
  EMPLOYEE_ID,
  FULL_NAME
FROM
  EMP_EX1
WHERE
  FULL_NAME = 'John Doe';

SET TIMING OFF;
-- 비고유 Index 생성 (중복된 데이터 존재하는 열에)
CREATE INDEX EMP_EX1_IDX ON EMP_EX1 (FULL_NAME);
-- 재검색
SET TIMING ON;

SELECT DISTINCT
  EMPLOYEE_ID,
  FULL_NAME
FROM
  EMP_EX1
WHERE
  FULL_NAME = 'John Doe';

SET TIMING OFF;
-- 결과: 차이가 없거나 오히려 느림 (인덱스에 중복된 데이터 존재?)
DROP INDEX EMP_EX1_IDX;
--
CREATE INDEX EMP_EX1_IDX_JID ON EMP_EX1 (JOB_ID);

DROP INDEX EMP_EX1_IDX_JID;
-- 인덱스 재생성
ALTER INDEX EMP_EX1_IDX_JID REBUILD;
--
--
-- EMPLOYEE_ID가 Unique한 테이블 생성
EXEC DROPTABLE('JAVALINK.EMP_EX2');
EXEC DROPSEQUENCE('JAVALINK.EMP_EX2_SEQ');

CREATE TABLE EMP_EX2
  AS
    SELECT
      EMPLOYEE_ID,
      FULL_NAME,
      EMAIL,
      JOB_ID,
      SALARY,
      DEPARTMENT_ID
    FROM
      EMP_EX1;

CREATE SEQUENCE EMP_EX2_SEQ MINVALUE 0 START WITH 1 INCREMENT BY 1;

UPDATE EMP_EX2
SET
  EMPLOYEE_ID = EMP_EX2_SEQ.NEXTVAL;
--
CREATE UNIQUE INDEX EMP_EX2_IDX ON EMP_EX2 (EMPLOYEE_ID);
--
SET TIMING ON;

SELECT DISTINCT
  EMPLOYEE_ID,
  FULL_NAME
FROM
  EMP_EX2
WHERE
  FULL_NAME = 'John Doe';

SET TIMING OFF;
--