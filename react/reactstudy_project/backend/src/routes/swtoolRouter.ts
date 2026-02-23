import express, { type Request, type Response } from 'express';
import { swtoolsRepository as repo } from '../repositories/swtoolRepository';

export const swtoolsRouter = express.Router();

swtoolsRouter.get('/', async (req: Request, res: Response) => {
  try {
    const tools = await repo.getAllTools();
    res.json(tools);
  } catch (e) {
    console.error('Database connection error:', e);
    res.status(500).json({ error: 'Internal Server Error' });
  }
});

swtoolsRouter.post('/', (req: Request, res: Response) => {
  const param = req.body;
});
