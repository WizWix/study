import express, { type Request, type Response } from 'express';

export const usersRouter = express.Router();

usersRouter.get('/', (req: Request, res: Response) => {
  res.send({ message: 'USERS GET' });
});

usersRouter.post('/', (req: Request, res: Response) => {
  res.send({ message: 'USERS POST' });
});
