-- Import this to MySQL DB
create table if not exists springboot.sc02_users
(
  id       varchar(8) primary key,
  password varchar(8),
  name     varchar(20),
  role     varchar(5)
);
--
insert into springboot.sc02_users
values ('test', 'test123', '관리자', 'ADMIN');
--
insert into springboot.sc02_users
values ('user1', 'user1', '홍길동', 'USER');
--
insert into springboot.sc02_users
values ('test2', 'test123', '관리자', 'ADMIN');
--
insert into springboot.sc02_users
values ('user2', 'user1', '홍길동', 'USER');
--
--
create table if not exists springboot.sc02_board
(
  seq     int primary key,
  title   varchar(200),
  writer  varchar(20),
  content text,
  regdate datetime default current_timestamp,
  cnt     int      default 0
);
--
insert into springboot.sc02_board(seq, title, writer, content)
values (1, '가입인사', '관리자', '잘 부탁 드립니다...');
--
insert into springboot.sc02_board(seq, title, writer, content)
values (2, '글 1', '홍길동', '자네는 선 끝을 맡게.');
--
