import { type Request, type Response } from 'express';
import jwt from 'jsonwebtoken';

export const JWT_SECRET = 'test';

export function jwtMiddleware(req: Request, res: Response, next: any) {
  const token = req.cookies.access_token;
  if (!token) return next();

  req.user = undefined; // clear user to be safe

  try {
    const decoded = jwt.verify(token, JWT_SECRET) as { username: string };
    req.user = decoded;
    return next();
  } catch (e) {
    res.clearCookie('access_token');
    return next();
  }
}
