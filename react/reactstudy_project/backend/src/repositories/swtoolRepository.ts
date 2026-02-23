import * as z from 'zod';
import { mysql } from '../modules/db';

export const SWToolSchema = z.object({
  swt_code: z.string(),
  swt_toolname: z.string().nullable(),
  swt_function: z.string().nullable(),
  swt_imagepath: z.string().nullable(),
  swt_big_imagepath: z.string().nullable(),
  swt_comments: z.string().nullable(),
  swt_demo_site: z.string().nullable(),
  swt_manual_path: z.string().nullable(),
  swt_github_url: z.string().nullable(),
  reg_date: z.string().nullable(),
  reg_user: z.string().nullable(),
  update_date: z.string().nullable(),
  update_user: z.string().nullable(),
});

export type SWTool = z.infer<typeof SWToolSchema>;

export const swtoolsRepository = {
  async getAllTools(): Promise<SWTool[]> {
    const rows = await mysql`SELECT * FROM react.react_swtool ORDER BY reg_date DESC`;
    return rows as SWTool[];
  },
  async getByCode(code: string): Promise<SWTool | null> {
    const [row] = await mysql`SELECT * FROM react_swtool WHERE swt_code = ${code}`;
    return (row as SWTool) || null;
  },
  async searchTools(name?: string): Promise<SWTool[]> {
    if (!name) return this.getAllTools();

    const rows = await mysql`SELECT * FROM react_swtool WHERE swt_toolname LIKE ${`%${name}%`}`;
    return rows as SWTool[];
  },
};
