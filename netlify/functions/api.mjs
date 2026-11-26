import { Readable } from 'node:stream';
import { handle } from '../../server/index.mjs';

export const config = { path: '/api/*' };

export default async function api(request) {
  const input = request.body ? Readable.fromWeb(request.body) : Readable.from([]);
  input.method = request.method;
  input.url = request.url;
  input.headers = Object.fromEntries(request.headers);
  let response;
  await handle(input, {
    writeHead(status, headers) { response = { status, headers }; },
    end(body) { response = new Response(body, response); }
  });
  return response;
}
