-- #### Run as javalink ####
CLEAR SCREEN;
--
CREATE TABLE T_NCLOB (
  NUM  NUMBER
    CONSTRAINT PK_NCLOB PRIMARY KEY,
  DATA NCLOB
);
DELETE T_NCLOB; -- 테이블의 모든 줄 제거
SELECT * FROM T_NCLOB;
--------------------------------------------------------------------------------
