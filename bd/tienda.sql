-- =====================================================================
-- Base de datos del proyecto (MySQL)
-- Ejecutar una sola vez antes de iniciar la aplicación.
-- Como spring.jpa.hibernate.ddl-auto=validate, Hibernate NO crea las
-- tablas: solo verifica que existan y coincidan con las entidades.
-- =====================================================================

CREATE DATABASE IF NOT EXISTS tienda;
USE tienda;

CREATE TABLE categoria (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255)
);

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255),
    precio DECIMAL(38,2),
    stock INT NOT NULL,
    categoria_id INT,
    FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

CREATE TABLE pedido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATETIME(6),
    total DECIMAL(38,2)
);

CREATE TABLE linea_pedido (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pedido_id INT,
    producto_id INT,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(38,2),
    FOREIGN KEY (pedido_id) REFERENCES pedido(id),
    FOREIGN KEY (producto_id) REFERENCES producto(id)
);

-- La API no tiene endpoints para crear categorías: se cargan directamente aquí
INSERT INTO categoria (nombre) VALUES ('Ropa'), ('Calzado'), ('Accesorios'), ('Electrónica'), ('Almacén');

-- Productos de ejemplo (opcional)
INSERT INTO producto (nombre, precio, stock, categoria_id) VALUES
    ('Remera', 15000.00, 10, 1),
    ('Zapatillas', 85000.00, 5, 2),
    ('Auriculares', 32000.00, 8, 4),
    ('Café molido 500g', 9500.00, 20, 5);
