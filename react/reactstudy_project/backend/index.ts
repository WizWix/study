import cookieParser from 'cookie-parser';
import cors from 'cors';
import express, { type NextFunction, type Request, type Response } from 'express';
import { isHttpError } from 'http-errors';
import { jwtMiddleware } from './src/jwt/jwt';
import { authRouter } from './src/routes/authRouter';
import { indexRouter } from './src/routes/indexRouter';
import { swtoolsRouter } from './src/routes/swtoolRouter';
import { usersRouter } from './src/routes/usersRouter';

function normalizePort(val: string | number): string | number | boolean {
  const port = parseInt(val as string, 10);
  if (isNaN(port)) return val; // named pipe
  if (port >= 0) return port; // port number
  return false;
}

const app = express();
const port = normalizePort(process.env.PORT || 4000);

app.set('port', port);

app.use((req: Request, res: Response, next: NextFunction) => {
  const start = performance.now();
  res.on('finish', () => {
    const duration = (performance.now() - start).toFixed(2);
    const status = res.statusCode;
    const colors = {
      reset: '\x1b[0m',
      green: '\x1b[32m',
      yellow: '\x1b[33m',
      red: '\x1b[31m',
      magenta: '\x1b[35m',
      cyan: '\x1b[36m',
    };

    let statusColor = colors.reset;
    if (status >= 500) statusColor = colors.magenta;
    else if (status >= 400) statusColor = colors.red;
    else if (status >= 300) statusColor = colors.yellow;
    else if (status >= 200) statusColor = colors.green;

    console.log(`${colors.cyan}[${req.method}]${colors.reset} ${req.url} ${statusColor}${status}${colors.reset} (${duration}ms)`);
  });
  next();
});
app.use(cookieParser());
app.use(express.json());
app.use(jwtMiddleware);
app.use(express.urlencoded({ extended: false }));
app.use(
  cors({
    origin: 'http://localhost:3000',
    methods: ['GET', 'POST', 'PUT', 'DELETE'],
    credentials: true,
  }),
);

// Routes
app.use('/', indexRouter);
app.use('/users', usersRouter);
app.use('/api/auth', authRouter);
app.use('/api/swtool', swtoolsRouter);

// Catch 404 (must be placed after routes)
app.use((req: Request, res: Response) => res.status(404).json({ error: 'Not Found' }));

// Error handler
app.use((err: unknown, req: Request, res: Response, next: NextFunction) => {
  const status = isHttpError(err) ? err.status : 500;
  const message = isHttpError(err) ? err.message : 'Internal Server Error';
  res.status(status).json({
    error: {
      message,
      ...(process.env.NODE_ENV === 'development' && { stack: err instanceof Error ? err.stack : err }),
    },
  });
});

const server = app.listen(port, () => {
  const addr = server.address();
  const bind = typeof addr === 'string' ? `pipe ${addr}` : `port ${addr?.port}`;
  console.log(`🚀 Server running on ${bind}`);
});

server.on('error', (error: NodeJS.ErrnoException) => {
  if (error.syscall !== 'listen') throw error;

  const bind = typeof port === 'string' ? `Pipe ${port}` : `Port ${port}`;

  switch (error.code) {
    case 'EACCES':
      console.error(`❌ ${bind} requires elevated privileges`);
      process.exit(1);
    case 'EADDRINUSE':
      console.error(`❌ ${bind} is already in use`);
      process.exit(1);
    default:
      throw error;
  }
});

export default app;
