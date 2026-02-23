import express, { type Request, type Response } from 'express';

export const indexRouter = express.Router();

indexRouter.get('/', (req: Request, res: Response) => {
  res.send({ message: 'INDEX GET' });
});

indexRouter.post('/', (req: Request, res: Response) => {
  res.send({ message: 'INDEX POST' });
});
