// URL base de la API REST Spring Boot corriendo en GitHub Codespaces (puerto 8080 público)
const API_URL = 'https://producto-api-pjgvqp6vvq69c7xrp-8080.app.github.dev/api/productos';

/** Sirve la página web del CRUD */
function doGet() {
  return HtmlService.createHtmlOutputFromFile('Index')
    .setTitle('CRUD Productos - Spring Boot + Apps Script')
    .addMetaTag('viewport', 'width=device-width, initial-scale=1');
}

/** Función auxiliar que invoca la API REST con UrlFetchApp */
function llamarApi_(metodo, ruta, cuerpo) {
  const opciones = {
    method: metodo,
    contentType: 'application/json',
    muteHttpExceptions: true
  };
  if (cuerpo) opciones.payload = JSON.stringify(cuerpo);

  const resp = UrlFetchApp.fetch(API_URL + (ruta || ''), opciones);
  const codigo = resp.getResponseCode();
  const texto = resp.getContentText();
  if (codigo >= 400) {
    throw new Error('Error ' + codigo + ' de la API: ' + texto);
  }
  return texto ? JSON.parse(texto) : null;
}

// ===== Operaciones CRUD (llamadas desde Index.html con google.script.run) =====

// READ  -> GET /api/productos
function listarProductos() {
  return llamarApi_('get', '');
}

// READ  -> GET /api/productos/{id}
function obtenerProducto(id) {
  return llamarApi_('get', '/' + id);
}

// CREATE -> POST /api/productos
function crearProducto(producto) {
  return llamarApi_('post', '', producto);
}

// UPDATE -> PUT /api/productos/{id}
function actualizarProducto(id, producto) {
  return llamarApi_('put', '/' + id, producto);
}

// DELETE -> DELETE /api/productos/{id}
function eliminarProducto(id) {
  llamarApi_('delete', '/' + id);
  return true;
}
