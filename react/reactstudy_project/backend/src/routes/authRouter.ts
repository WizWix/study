import express, { type Request, type Response } from 'express';
import jwt from 'jsonwebtoken';
import * as z from 'zod';
import { JWT_SECRET } from '../jwt/jwt';

export const authRouter = express.Router();

const users = [{ username: '123', password: '123' }];

authRouter.post('/register', async (req: Request, res: Response) => {
  const schema = z.object({
    username: z.string().min(3).max(20).regex(/^[a-zA-Z0-9]+$/, 'Username must be alphanumeric (letters and numbers only)'),
    password: z.string().min(1, 'Password is required')
  });

  const result = schema.safeParse(req.body);
  if (!result.success) return res.status(400).json(z.treeifyError(result.error).errors);

  const { username, password } = req.body;

  try {
    const exists = users.find((u) => u.username === username);
    if (exists) return res.sendStatus(409);

    const newUser = { username, password, serialize: () => ({ username }) };
    users.push(newUser);

    const token = jwt.sign({ username: newUser.username }, JWT_SECRET, { expiresIn: '7d' });

    res.cookie('access_token', token, {
      maxAge: 1000 * 60 * 60 * 24 * 7,
      httpOnly: true,
    });

    res.json(newUser.serialize());
  } catch (e) {
    res.status(500).json({ message: e instanceof Error ? e.message : 'Internal Server Error' });
  }
});

authRouter.post('/login', async (req: Request, res: Response) => {
  const { username, password } = req.body;

  if (!username || !password) return res.sendStatus(401);

  try {
    const user = users.find((u) => u.username === username && u.password === password);
    if (!user) return res.sendStatus(401);

    const token = jwt.sign({ username: user.username }, JWT_SECRET, { expiresIn: '7d' });

    res.cookie('access_token', token, {
      maxAge: 1000 * 60 * 60 * 24 * 7,
      httpOnly: true,
    });

    res.json({ username: user.username });
  } catch (e) {
    res.status(500).send(e);
  }
});

authRouter.get('/check', (req: Request, res: Response) => {
  const user = req.user;
  if (!user) return res.sendStatus(401);
  res.json(user);
});

authRouter.post('/logout', (req: Request, res: Response) => {
  res.clearCookie('access_token');
  res.sendStatus(204);
});
