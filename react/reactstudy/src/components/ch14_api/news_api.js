import { file } from 'bun';
import { join } from 'path';

const BASE_PATH = import.meta.dir;

const categoryMap = {
  business: join(BASE_PATH, 'news/business.json'),
  entertainment: join(BASE_PATH, 'news/entertainment.json'),
  health: join(BASE_PATH, '/news/health.json'),
  science: join(BASE_PATH, 'news/science.json'),
  sports: join(BASE_PATH, 'news/sports.json'),
  technology: join(BASE_PATH, 'news/technology.json'),
};

const DEFAULT_FILE = join(BASE_PATH, 'news/all.json');

Bun.serve({
  port: 1234,
  async fetch(req) {
    const url = new URL(req.url);

    const corsHeaders = {
      'Access-Control-Allow-Origin': '*',
      'Access-Control-Allow-Methods': 'GET, OPTIONS',
      'Access-Control-Allow-Headers': 'Content-Type',
    };

    if (req.method === 'OPTIONS') return new Response('ok', { headers: corsHeaders });

    let status = 404;
    let responseBody = { error: 'Not Found' };

    if (url.pathname === '/news/v2/top-headlines') {
      const category = url.searchParams.get('category');
      let filePath;

      if (!category || category === 'all') filePath = DEFAULT_FILE;
      else if (categoryMap[category]) filePath = categoryMap[category];
      else {
        console.log(`[${new Date().toISOString()}] GET ${url.pathname}${url.search} - 404 (Invalid Category)`);
        return Response.json({ error: 'Invalid category' }, { status, headers: corsHeaders });
      }

      const jsonFile = file(filePath);

      try {
        if (await jsonFile.exists()) {
          status = 200;
          const data = await jsonFile.json();
          console.log(`[${new Date().toISOString()}] GET ${url.pathname}${url.search} - ${status}`);
          return Response.json(data, { status, headers: corsHeaders });
        }
      } catch (e) {
        status = 404;
      }
    }

    console.log(`[${new Date().toISOString()}] GET ${url.pathname}${url.search} - ${status}`);
    return Response.json(responseBody, { status, headers: corsHeaders });
  },
});

console.log('Pseudo-API Server is running on http://localhost:1234');
