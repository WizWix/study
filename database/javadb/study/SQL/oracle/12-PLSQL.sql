-- #### Run as JAVALINK ####
CLEAR SCREEN;
--
-- PL/SQL (Procedural Language / Structured Query Language): 절차적 질의어
--   - Oracle 전용 SQL 문법
--   - 블록 단위, 변수/조건/반복/비교 처리 가능
-- T-SQL:
--   - MySQL 전용 SQL 문법
--
--
-- PL/SQL 블록 유형:
--   - 익명 블록(Anonymous Block)
--   - 프로시저(Procedure)
--   - 함수(Function)
--
SET TIMING ON; -- 실행 시간 표시
/

SET TIMING OFF; -- 실행 시간 숨기기 (기본값)
/

--
-- 익명 블록
-- DBMS_OUTPUT 사용 전 설정
SET SERVEROUTPUT ON;
/

BEGIN
  DBMS_OUTPUT.PUT_LINE('HELLO WORLD!');
END;
/

-- PL/SQL 기본 문법
--   - Scalar 변수: NUMBER, VARCHAR2 etc.
--   - Reference 변수: %TYPE, %ROWTYPE

-- 익명 블록 01
DECLARE
  EID NUMBER (4);
  ENAME VARCHAR2 (50);
BEGIN
  EID := 100;
  ENAME := 'Steven King';
  DBMS_OUTPUT.PUT_LINE ('사번/이름');
  DBMS_OUTPUT.PUT_LINE ('------------');
  DBMS_OUTPUT.PUT_LINE (EID || '/' || ENAME);
END;
/

-- 익명 블록 02
DECLARE
  EID E_EMP.EMPLOYEE_ID%TYPE;
  ENAME E_EMP.FULL_NAME%TYPE;
BEGIN
DBMS_OUTPUT.PUT_LINE ('사번/이름');

DBMS_OUTPUT.PUT_LINE ('-------------');

SELECT
  EMPLOYEE_ID,
  FULL_NAME
INTO
  EID,
  ENAME
FROM
  E_EMP
WHERE
  FULL_NAME = 'Steven King';

DBMS_OUTPUT.PUT_LINE (EID
                      || '/'
                      || ENAME);

END;
/
--
-- TYPE 정의
DECLARE
  TYPE EMP_TBL_TYPE IS
    TABLE OF E_EMP.FULL_NAME%TYPE INDEX BY BINARY_INTEGER;
  TYPE JOB_TBL_TYPE IS
    TABLE OF E_EMP.JOB_ID%TYPE INDEX BY BINARY_INTEGER;
  EMP_TBL EMP_TBL_TYPE;
  JOB_TBL JOB_TBL_TYPE;
  I BINARY_INTEGER := 0;
BEGIN
FOR K IN (
  SELECT
    FULL_NAME,
    JOB_ID
  FROM
    E_EMP
) LOOP
  I := I + 1;
  EMP_TBL (I) := K.FULL_NAME;
  JOB_TBL (I) := K.JOB_ID;
END LOOP;

FOR J IN 1..I LOOP
  DBMS_OUTPUT.PUT_LINE (RPAD (
    EMP_TBL (J),
    12
  )
                        || '/'
                        || RPAD (
    JOB_TBL (J),
    9
  ));
END LOOP;

END;
/

--
-- RECORD TYPE: 여러 개의 열을 묶어 하나의 레코드 타입으로 변수 선언
DECLARE
  TYPE EMP_RECORD_TYPE IS RECORD (
      EID   E_EMP.EMPLOYEE_ID%TYPE,
      ENAME E_EMP.FULL_NAME%TYPE,
      JOB   E_EMP.JOB_ID%TYPE,
      DID   E_EMP.DEPARTMENT_ID%TYPE
  );
  EMP_RECORD EMP_RECORD_TYPE;
BEGIN
  SELECT
    EMPLOYEE_ID,
    FULL_NAME,
    JOB_ID,
    DEPARTMENT_ID
  INTO EMP_RECORD
  FROM
    E_EMP
  WHERE
    FULL_NAME = 'Steven King';

  DBMS_OUTPUT.PUT_LINE ('사원번호 ' || TO_CHAR (EMP_RECORD.EID));
  DBMS_OUTPUT.PUT_LINE ('이름 ' || TO_CHAR (EMP_RECORD.ENAME));
  DBMS_OUTPUT.PUT_LINE ('담당업무 ' || TO_CHAR (EMP_RECORD.JOB));
  DBMS_OUTPUT.PUT_LINE ('부서 ' || TO_CHAR (EMP_RECORD.DID));
END;
/
--------------------------------------------------------------------------------
