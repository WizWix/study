-- Import this to MySQL DB
create table springboot.sc03_employee
(
  empno int primary key,
  ename varchar(50),
  job   varchar(50)
);
--
insert ignore into springboot.sc03_employee
values (7839, 'KING', 'PRESIDENT');
--
insert ignore into springboot.sc03_employee
values (7566, 'JONES', 'MANAGER');
--
insert ignore into springboot.sc03_employee
values (7698, 'BLAKE', 'MANAGER');
--
insert ignore into springboot.sc03_employee
values (7782, 'CLARK', 'MANAGER');
--
