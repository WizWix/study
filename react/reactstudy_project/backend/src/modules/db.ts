import { SQL } from 'bun';

export const mysql = new SQL({
  adapter: 'mysql',
  hostname: 'mydb.c9oe0quqg0v8.ap-northeast-2.rds.amazonaws.com',
  port: 3306,
  database: 'react',
  username: 'react',
  password: 'react',
  // connection pool
  max: 20,
  idleTimeout: 30,
  maxLifetime: 0,
  connectionTimeout: 30,
});
