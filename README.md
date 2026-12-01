# ProyFinal – API de productos y pedidos (cpesaresi)

API REST para la gestión de productos, categorías y pedidos de una tienda, desarrollada con Spring Boot. Los datos se guardan en una base MySQL. Incluye un front-end simple en HTML/CSS/JS.

## Tecnologías

- Java 17
- Spring Boot 4.2.0 (Spring Web MVC)
- Spring Data JPA / Hibernate
- MySQL
- Lombok
- Maven (incluye Maven Wrapper)

## Estructura del proyecto

```
src/main/java/com/pf_cpesarei/cpesaresi/
├── CpesaresiApplication.java          # Clase principal
├── config/
│   └── CorsConfig.java                # Permite llamadas desde el front (Live Server :5500)
├── controladores/
│   ├── ProductoControlador.java       # /productos
│   ├── CategoriaControlador.java      # /categorias
│   └── PedidoControlador.java         # /pedidos
├── servicios/
│   ├── ProductoService.java           # Lógica de productos
│   ├── CategoriaService.java
│   └── PedidoService.java             # Alta de pedidos y descuento de stock
├── repositorios/
│   ├── ProductoRepository.java
│   ├── CategoriaRepository.java
│   ├── PedidoRepository.java
│   └── LineaPedidoRepository.java
├── modelos/
│   ├── Producto.java                  # Entidad (precio BigDecimal, categoría @ManyToOne)
│   ├── Categoria.java
│   ├── Pedido.java
│   └── LineaPedido.java
├── dto/
│   ├── PedidoRequest.java / ItemPedidoRequest.java
│   ├── PedidoResponse.java / LineaPedidoResponse.java
│   └── ProductoConCategoria.java
├── utilidades/
│   ├── Validador.java                 # Validaciones de nombre, precio, stock y categoría
│   └── Consola.java                   # Utilidades de consola (pausar / limpiar)
└── excepciones/
    ├── GlobalExceptionHandler.java    # Excepción -> código HTTP
    ├── ProductoNoEncontradoException.java
    ├── ProductoDuplicadoException.java
    ├── ProductoEnPedidoException.java
    ├── PedidoNoEncontradoException.java
    └── StockInsuficienteException.java

bd/tienda.sql      # Script de creación de la base, tablas y datos de ejemplo
front/             # index.html, styles.css, script.js
pruebas.http       # Peticiones de prueba (extensión REST Client de VS Code)
```

Arquitectura en capas: **controladores → servicios → repositorios → base de datos**.

## Base de datos

1. Tener MySQL en `localhost:3306`.
2. Ejecutar `bd/tienda.sql` (crea la base `tienda`, las tablas `categoria`, `producto`, `pedido`, `linea_pedido` y carga datos de ejemplo).
3. Si el usuario o la contraseña de MySQL no son `root` / vacía, modificarlos en `src/main/resources/application.properties`.

Como `ddl-auto` está en `validate`, Hibernate no crea tablas: solo verifica que coincidan con las entidades.

## Cómo ejecutar

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

La API queda en `http://localhost:8080`.

El front se abre con **Live Server** de VS Code sobre `front/index.html` (puerto 5500, ya habilitado en `CorsConfig`).

## Endpoints

| Método | Ruta | Respuesta |
|---|---|---|
| GET | `/productos` | 200 – lista |
| GET | `/productos?nombre=texto` | 200 – búsqueda por nombre |
| GET | `/productos/{id}` | 200 / 404 |
| GET | `/productos/categoria/{nombre}` | 200 – lista (puede ser `[]`) |
| GET | `/productos/valor-inventario` | 200 – suma de precio × stock |
| GET | `/productos/con-categoria` | 200 – productos con nombre de categoría |
| POST | `/productos` | 201 / 400 / 409 (nombre repetido) |
| PUT | `/productos/{id}` | 200 / 400 / 404 / 409 |
| DELETE | `/productos/{id}` | 204 / 404 / 409 (figura en pedidos) |
| GET | `/categorias` | 200 – lista |
| POST | `/pedidos` | 201 / 400 (stock insuficiente, datos inválidos) / 404 |
| GET | `/pedidos` | 200 – lista |
| GET | `/pedidos/{id}` | 200 / 404 |

Al crear o editar un producto, la categoría se envía como objeto: `"categoria": { "id": 1 }`.

Cuerpo de `POST /pedidos`:

```json
{ "items": [ { "productoId": 1, "cantidad": 2 }, { "productoId": 2, "cantidad": 1 } ] }
```
