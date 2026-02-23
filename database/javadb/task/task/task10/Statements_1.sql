-- 영화 Star Wars를 대상으로 데이터베이스 객체들을 생성한후 무결성 제약조건을 테스트해 보기
-- 01. 다음과 같은 내용으로 테이블을 생성해 보자. (Javalink 사용자로 로그인)
--    * STAR_WARS (영화 정보를 저장한다)
--      - EPISODE_ID: 에피소드 아이디로써, 숫자형 타입으로 기본 키가 된다.
--      - EPISODE_NAME: 에피소드에 따른 영화 제목이며, 가변 길이 문자형 타입(50 BYTE)이다.
--      - OPEN_YEAR: 개봉년도로써, 역시 숫자형 타입이다.
--    * CHARACTERS (등장인물 정보를 저장한다)
--      - CHARACTER_ID: 등장인물 아이디로써, 숫자형 타입(5자리)으로 기본 키가 된다.
--      - CHARACTER_NAME: 등장인물 명으로 가변 길이 문자형 타입(30 BYTE)이다. 
--      - MASTER_ID: 등장인물이 제다이일 경우 마스터 아이디 값을 가진다. 역시 숫자형(5자리)이다.
--      - ROLE_ID: 등장인물의 역할 아이디로써, INTEGER 타입이다.
--      - EMAIL: 등장인물의 이메일 주소로 가변길이 문자형 타입(40 BYTE)이다.
--    * CASTING (등장인물과 실제 배우의 정보를 저장한다)
--      - EPISODE_ID: 에피소드 아이디로써, 숫자형 타입(5자리)으로 기본 키가 된다.
--      - CHARACTER_ID: 등장인물 아이디로써, 숫자형 타입(5자리)이며 참조 키가 된다.
--      - REAL_NAME : 등장인물의 실제 이름으로, 가변길이 문자형 타입(30 BYTE)이다.
EXEC DROPTABLE('JAVALINK.SW_MOVIE');
EXEC DROPTABLE('JAVALINK.SW_CHARACTER');
EXEC DROPTABLE('JAVALINK.SW_CASTING');
EXEC DROPTABLE('JAVALINK.SW_ROLE');
CLEAR SCREEN;

CREATE TABLE JAVALINK.SW_MOVIE (
  EPISODE_ID   NUMBER (5)
    CONSTRAINT PK_SWMV PRIMARY KEY,
  EPISODE_NAME VARCHAR (50),
  OPEN_YEAR    NUMBER
);

CREATE TABLE JAVALINK.SW_CHARACTER (
  CHARACTER_ID   NUMBER (5)
    CONSTRAINT PK_SWCH PRIMARY KEY,
  CHARACTER_NAME VARCHAR2 (30),
  MASTER_ID      NUMBER (5),
  ROLE_ID        INTEGER,
  EMAIL          VARCHAR2 (40)
);

CREATE TABLE JAVALINK.SW_CASTING (
/*
  EPISODE_ID   NUMBER (5)
    CONSTRAINT PK_SWCS PRIMARY KEY,
  CHARACTER_ID NUMBER (5)
    CONSTRAINT FK_SWCS
      REFERENCES JAVALINK.SW_CHARACTER (CHARACTER_ID),
  REAL_NAME    VARCHAR2 (30)
*/
  EPISODE_ID   NUMBER (5),
  CHARACTER_ID NUMBER (5)
    CONSTRAINT FK_SWCS
      REFERENCES JAVALINK.SW_CHARACTER (CHARACTER_ID),
  REAL_NAME    VARCHAR2 (30),
  CONSTRAINT PK_SWCS PRIMARY KEY (EPISODE_ID,
                                  CHARACTER_ID)
);
-- CASTING is empty

CREATE TABLE JAVALINK.SW_ROLE (
  ROLE_ID   INTEGER
    CONSTRAINT PK_SWRL PRIMARY KEY,
  ROLE_NAME VARCHAR (30)
);

CLEAR SCREEN;
-- 02. INSERT 문을 사용하여 STAR_WARS 테이블에 다음과 같이 데이터를 저장해보자.
--      EPISODE_ID EPISODE_NAME OPEN_YEAR
--      ---------- ------------ ---------
--      4 새로운 희망(A New Hope) 1977
--      5 제국의 역습(The Empire Strikes Back) 1980
--      6 제다이의 귀환(Return of the Jedi) 1983
--      1 보이지 않는 위험(The Phantom Menace) 1999
--      2 클론의 습격(Attack of the Clones) 2002
--      3 시스의 복수(Revenge of the Sith) 2005
INSERT INTO JAVALINK.SW_MOVIE VALUES (4, '새로운 희망(A New Hope)', 1977);
INSERT INTO JAVALINK.SW_MOVIE VALUES (5, '제국의 역습(The Empire Strikes Back)', 1980);
INSERT INTO JAVALINK.SW_MOVIE VALUES (6, '제다이의 귀환(Return of the Jedi)', 1983);
INSERT INTO JAVALINK.SW_MOVIE VALUES (1, '보이지 않는 위협(The Phantom Menace)', 1999);
INSERT INTO JAVALINK.SW_MOVIE VALUES (2, '클론의 습격(Attack of the Clones)', 2002);
INSERT INTO JAVALINK.SW_MOVIE VALUES (3, '시스의 복수(Revenge of the Sith)', 2005);
-- 03. CHARACTERS 테이블에 다음의 데이터를 저장해보자.
--      CHARACTER_ID CHARACTER_NAME EMAIL
--      ------------ -------------- -----
--      1 루크 스카이워커 luke@jedai.com
--      2 한 솔로 solo@alliance.com
--      3 레이아 공주 leia@alliance.com
--      4 오비완 케노비 Obi-Wan@jedai.com
--      5 다쓰 베이더 vader@sith.com
--      6 다쓰 베이더(목소리) Chewbacca@alliance.com
--      7 C-3PO c3po@alliance.com
--      8 R2-D2 r2d2@alliance.com
--      9 츄바카 Chewbacca@alliance.com
--      10 랜도 칼리시안
--      11 요다(목소리) yoda@jedai.com
--      12 다스 시디어스
--      13 아나킨 스카이워커 Anakin@jedai.com
--      14 콰이곤 진
--      15 아미달라 여왕
--      16 아나킨 어머니
--      17 자자빙크스(목소리) jaja@jedai.com
--      18 다스 몰
--      19 장고 펫
--      20 마스터 윈두 windu@jedai.com
--      21 듀크 백작 dooku@jedai.com
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (1, '루크 스카이워커', 'luke@jedai.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (2, '한 솔로', 'solo@alliance.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (3, '레이아 공주', 'leia@alliance.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (4, '오비완 케노비', 'Obi-Wan@jedai.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (5, '다쓰 베이더', 'vader@sith.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (6, '다쓰 베이더(목소리)', 'Chewbacca@alliance.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (7, 'C-3PO', 'c3po@alliance.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (8, 'R2-D2', 'r2d2@alliance.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (9, '츄바카', 'Chewbacca@alliance.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME) VALUES (10, '랜도 칼리시안');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (11, '요다(목소리)', 'yoda@jedai.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME) VALUES (12, '다스 시디어스');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (13, '아나킨 스카이워커', 'Anakin@jedai.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME) VALUES (14, '콰이곤 진');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME) VALUES (15, '아미달라 여왕');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME) VALUES (16, '아나킨 어머니');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (17, '자자빙크스(목소리)', 'jaja@jedai.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME) VALUES (18, '다스 몰');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME) VALUES (19, '장고 펫');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (20, '마스터 윈두', 'windu@jedai.com');
INSERT INTO JAVALINK.SW_CHARACTER (CHARACTER_ID, CHARACTER_NAME, EMAIL) VALUES (21, '듀크 백작', 'dooku@jedai.com');
-- 04. ROLES 테이블에 다음의 데이터를 저장해보자
--      ROLE_ID ROLE_NAME
--      ------- ---------
--      1001 제다이
--      1002 시스
--      1003 반란군
INSERT INTO JAVALINK.SW_ROLE (ROLE_ID, ROLE_NAME) VALUES (1001, '제다이');
INSERT INTO JAVALINK.SW_ROLE (ROLE_ID, ROLE_NAME) VALUES (1002, '시스');
INSERT INTO JAVALINK.SW_ROLE (ROLE_ID, ROLE_NAME) VALUES (1003, '반란군');
-- 05. CHARACTERS 테이블에는 ROLE_ID 란 컬럼이 있는데, 이 값은 ROLES 테이블의 ROLE_ID 값을 참조한다.
--     CHARACTERS 테이블을 변경하여 ROLE_ID 컬럼이 ROLES 테이블의 ROLE_ID 값을 참조하도록 참조키를 생성하기.
ALTER TABLE JAVALINK.SW_CHARACTER
  ADD CONSTRAINT FK_ROLEID
    FOREIGN KEY (ROLE_ID)
      REFERENCES JAVALINK.SW_ROLE (ROLE_ID);
-- 06. 참조 키를 생성했으면, 다음으로 CHARACTERS 테이블의 ROLE_ID 값을 변경 하기.
--     값의 참조는 ROLES 테이블의 ROLE_ID 값을 참조한다. 예를 들면 루크 스카이워커, 오비완 캐노비, 요다 등은 제다이 기사이므로 1001 값을 가질 것이며, 다쓰 베이더, 다쓰 몰은 시스 족이므로 1002에 해당한다.
--     자신이 아는 범위 내에서 이 값을 갱신하는 UPDATE 문장을 작성 하기.
UPDATE JAVALINK.SW_CHARACTER
SET
  ROLE_ID = 1001
WHERE
  EMAIL LIKE '%jedai.com';

UPDATE JAVALINK.SW_CHARACTER
SET
  ROLE_ID = 1002
WHERE
  EMAIL LIKE '%sith.com';

UPDATE JAVALINK.SW_CHARACTER
SET
  ROLE_ID = 1003
WHERE
  EMAIL LIKE '%alliance.com';
-- 07. CHARACTERS 테이블에는 MASTER_ID 란 컬럼이 있는데, 이 컬럼의 용도는 EMPLOYEES 테이블의 MANAGER_ID 와 그 역할이 같다.
--     즉 제다이나 시스에 속하는 인물 중 그 마스터의 CHARACTER_ID 값을 찾아 이 컬럼에 갱신하는 문장을 작성 하기.
--      제자 마스터
--      --- ----
--      아나킨 스카이워커 오비완 캐노비
--      루크 스카이워크 오비완 캐노비
--      마스터 윈두 요다
--      듀크 백작 요다
--      다쓰 베이더 다쓰 시디어스
--      다쓰 몰 다쓰 시디어스
--      오비완 캐노비 콰이곤 진
--      콰이곤 진 듀크 백작
UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '오비완 케노비'
  )
WHERE
  CHARACTER_NAME = '아나킨 스카이워커';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '오비완 케노비'
  )
WHERE
  CHARACTER_NAME = '루크 스카이워커';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '요다(목소리)'
  )
WHERE
  CHARACTER_NAME = '마스터 윈두';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '요다(목소리)'
  )
WHERE
  CHARACTER_NAME = '듀크 백작';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '다스 시디어스'
  )
WHERE
  CHARACTER_NAME = '다쓰 베이더';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '다스 시디어스'
  )
WHERE
  CHARACTER_NAME = '다쓰 베이더(목소리)';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '다스 시디어스'
  )
WHERE
  CHARACTER_NAME = '다스 몰';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '콰이곤 진'
  )
WHERE
  CHARACTER_NAME = '오비완 케노비';

UPDATE JAVALINK.SW_CHARACTER
SET
  MASTER_ID = (
    SELECT
      CHARACTER_ID
    FROM
      JAVALINK.SW_CHARACTER
    WHERE
      CHARACTER_NAME = '듀크 백작'
  )
WHERE
  CHARACTER_NAME = '콰이곤 진';
-- 08. CASTING 테이블의 기본 키는 EPISODE_ID와 CHARACTER_ID 이다. 이 두 컬럼은 각각 STAR_WARS와 CHARACTERS 테이블의 기본 키를 참조하고 있다.
--     CASTING 테이블에 각각 이 두 테이블의 컬럼을 참조하도록 참조 키를 생성 하기.
ALTER TABLE JAVALINK.SW_CASTING
  ADD CONSTRAINT FK_EID
    FOREIGN KEY (EPISODE_ID)
      REFERENCES JAVALINK.SW_MOVIE (EPISODE_ID);
/*
ALTER TABLE JAVALINK.SW_CASTING
  ADD CONSTRAINT FK_CID
    FOREIGN KEY (CHARACTER_ID)
      REFERENCES JAVALINK.SW_CHARACTER (CHARACTER_ID);
*/
-- This is already defined
-- 09. 다음 문장을 실행해 보자.
--     `DELETE ROLES WHERE ROLE_ID = 1001;`
--     이 문장을 실행하면 그 결과는 어떻게 되는가? 또한 그러한 결과가 나오는 이유는?
--     그럼에도 삭제하겠다면 어떤 Query문이 되는지 작성하기
DELETE JAVALINK.SW_ROLE
WHERE
  ROLE_ID = 1001;

ALTER TABLE JAVALINK.SW_CHARACTER DISABLE CONSTRAINT FK_ROLEID;
--ALTER TABLE JAVALINK.SW_CHARACTER MODIFY CONSTRAINT FK_ROLEID DISABLE;
DELETE JAVALINK.SW_ROLE
WHERE
  ROLE_ID = 1001;
--