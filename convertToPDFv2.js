const html2pdf = require('html2pdf.js');
const fs = require('fs');
const path = require('path');

const htmlFile = path.join(__dirname, 'ANALISIS_TECNICO_PROYECTO.html');
const htmlContent = fs.readFileSync(htmlFile, 'utf-8');
const outputFile = path.join(__dirname, 'ANALISIS_TECNICO_PROYECTO.pdf');

// Opciones para PDF
const opt = {
  margin: 10,
  filename: outputFile,
  image: { type: 'jpeg', quality: 0.98 },
  html2canvas: { scale: 2 },
  jsPDF: { orientation: 'portrait', unit: 'mm', format: 'a4' }
};

try {
  html2pdf()
    .set(opt)
    .from.string(htmlContent)
    .save()
    .then(() => {
      console.log('✓ PDF generado exitosamente');
      const stats = fs.statSync(outputFile);
      console.log('✓ Archivo:', outputFile);
      console.log('✓ Tamaño:', (stats.size / 1024).toFixed(2), 'KB');
    });
} catch (error) {
  console.error('Error:', error.message);
}
