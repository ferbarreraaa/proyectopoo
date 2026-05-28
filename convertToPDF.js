const nodeHtmlToImage = require('node-html-to-image');
const fs = require('fs');
const path = require('path');

const htmlFile = path.join(__dirname, 'ANALISIS_TECNICO_PROYECTO.html');
const htmlContent = fs.readFileSync(htmlFile, 'utf-8');
const outputFile = path.join(__dirname, 'ANALISIS_TECNICO_PROYECTO.pdf');

nodeHtmlToImage({
  output: outputFile,
  html: htmlContent,
  type: 'pdf',
  quality: 100,
  waitUntil: 'networkidle0',
  args: ['--no-sandbox', '--disable-setuid-sandbox'],
  puppeteerArgs: {
    headless: true
  }
})
.then(() => {
  console.log('✓ PDF generado exitosamente en:', outputFile);
  const stats = fs.statSync(outputFile);
  console.log('✓ Tamaño del archivo:', (stats.size / 1024).toFixed(2), 'KB');
})
.catch(err => {
  console.error('✗ Error al generar PDF:', err);
  process.exit(1);
});
