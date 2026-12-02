const http = require('http');
const fs = require('fs');
const path = require('path');

const PORT = process.env.PORT || 3001;
const ASSETS_DIR = path.join(__dirname, 'assets');
fs.mkdirSync(ASSETS_DIR, { recursive: true });

const MIME = {
  '.png': 'image/png',
  '.jpg': 'image/jpeg',
  '.jpeg': 'image/jpeg',
  '.webp': 'image/webp',
  '.gif': 'image/gif',
  '.svg': 'image/svg+xml'
};

const server = http.createServer((req, res) => {
  res.setHeader('Access-Control-Allow-Origin', '*');
  res.setHeader('Access-Control-Allow-Methods', 'GET, POST, OPTIONS');
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type');

  if (req.method === 'OPTIONS') {
    res.writeHead(204);
    res.end();
    return;
  }

  if (req.method === 'GET' && req.url === '/health') {
    res.writeHead(200, { 'Content-Type': 'application/json' });
    res.end(JSON.stringify({ status: 'ok', pasta: 'assets' }));
    return;
  }

  if (req.method === 'GET' && req.url.startsWith('/assets/')) {
    const nome = path.basename(decodeURIComponent(req.url.replace('/assets/', '')));
    const arquivo = path.join(ASSETS_DIR, nome);
    if (!fs.existsSync(arquivo)) {
      res.writeHead(404, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify({ erro: 'Imagem nao encontrada' }));
      return;
    }
    const ext = path.extname(arquivo).toLowerCase();
    res.writeHead(200, { 'Content-Type': MIME[ext] || 'application/octet-stream' });
    fs.createReadStream(arquivo).pipe(res);
    return;
  }

  if (req.method === 'POST' && req.url.startsWith('/upload/')) {
    const nome = path.basename(decodeURIComponent(req.url.replace('/upload/', '')));
    if (!nome) {
      res.writeHead(400, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify({ erro: 'Informe o nome do arquivo na URL: /upload/foto.jpg' }));
      return;
    }
    const destino = path.join(ASSETS_DIR, nome);
    const stream = fs.createWriteStream(destino);
    req.pipe(stream);
    stream.on('finish', () => {
      res.writeHead(201, { 'Content-Type': 'application/json' });
      res.end(JSON.stringify({ imagemPath: `assets/${nome}`, url: `http://localhost:${PORT}/assets/${nome}` }));
    });
    return;
  }

  res.writeHead(404, { 'Content-Type': 'application/json' });
  res.end(JSON.stringify({ erro: 'Rota nao encontrada' }));
});

server.listen(PORT, () => {
  console.log(`Servidor de imagens rodando em http://localhost:${PORT}/assets/`);
});
