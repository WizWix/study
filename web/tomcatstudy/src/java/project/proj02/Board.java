package project.proj02;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class Board {
  private int id;
  private String author; // 글 번호 (PK)
  private String title; // 글 제목
  private String content; // 글 내용
  private Date writeDate; // 작성일
  private int readCnt; // 조회수
  private int repRoot; // 답글 대상
  private int repStep; // 답글 단계
}
/*
DROP TABLE JAVALINK.BOARD;

DROP SEQUENCE JAVALINK.BOARD_ID_SEQ;

DROP PROCEDURE JAVALINK.BOARD_GET_ROW;

CREATE SEQUENCE JAVALINK.BOARD_ID_SEQ MINVALUE 0 START WITH 0;

CREATE TABLE JAVALINK.BOARD (
  ID        NUMBER,
  AUTHOR    VARCHAR2 (30) NOT NULL,
  TITLE     VARCHAR2 (150) NOT NULL,
  CONTENT   VARCHAR2 (3000) NOT NULL,
  WRITEDATE DATE DEFAULT SYSDATE,
  READCNT   NUMBER DEFAULT 0,
  REPROOT   NUMBER,
  REPSTEP   NUMBER,
  CONSTRAINT BOARD_PK PRIMARY KEY (ID)
);

ALTER TABLE JAVALINK.BOARD
  ADD CONSTRAINT BOARD_FK
    FOREIGN KEY (REPROOT)
      REFERENCES JAVALINK.BOARD (ID)
        ON DELETE SET NULL;

CREATE OR REPLACE PROCEDURE JAVALINK.BOARD_GET_ROW (
  P_ID IN NUMBER,
  O_CURSOR OUT SYS_REFCURSOR
) AS
BEGIN
  UPDATE JAVALINK.BOARD SET READCNT = READCNT + 1 WHERE ID = P_ID;
  OPEN O_CURSOR FOR SELECT * FROM JAVALINK.BOARD WHERE ID = P_ID;
END;

*/
