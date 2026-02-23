-- #### Run as JAVALINK ####
CLEAR SCREEN;
SET SERVEROUTPUT ON;

-- 커서(Cursor): ResultSet과 비슷한 개념
--              처리 결과가 여러 개의 행으로 구해지는 SELECT 문을 사용하기 위해서 필요
--              ResultSet에 DB 내용을 가져온 다음 하나의 행단위 처리
-- 암시적 커서: 하나의 행이 반환되었을 때 사용
-- 명시적 커서: 여러 행이 반환되었을 때 사용
EXEC DROPTABLE('JAVALINK.D01');

CREATE TABLE D01
  AS
    SELECT
      *
    FROM
      E_DEP;
--
SELECT * FROM D01;
--
CREATE OR REPLACE PROCEDURE CS01
IS
  VD D01%ROWTYPE;
  CURSOR C1 IS SELECT DEPARTMENT_ID, DEPARTMENT_NAME, LOCATION_ID FROM D01;
BEGIN
  DBMS_OUTPUT.PUT_LINE('부서번호/부서명/지역번호');
  DBMS_OUTPUT.PUT_LINE('------------------');
  OPEN C1;
  LOOP
    FETCH C1 INTO VD.DEPARTMENT_ID, VD.DEPARTMENT_NAME, VD.LOCATION_ID;
    EXIT WHEN C1%NOTFOUND;
    DBMS_OUTPUT.PUT_LINE(VD.DEPARTMENT_ID || '/' || VD.DEPARTMENT_NAME || '/' || VD.LOCATION_ID);
  END LOOP;
  CLOSE C1;
END;
/

EXEC CS01;
--