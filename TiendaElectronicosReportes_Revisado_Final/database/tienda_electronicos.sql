CREATE DATABASE IF NOT EXISTS tienda_electronicos CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE tienda_electronicos;

DROP TABLE IF EXISTS ventas;
DROP TABLE IF EXISTS productos;
DROP TABLE IF EXISTS clientes;
DROP TABLE IF EXISTS proveedores;

CREATE TABLE proveedores (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(150),
    correo VARCHAR(100),
    telefono VARCHAR(20)
);

CREATE TABLE productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL,
    descripcion VARCHAR(150) NOT NULL,
    cantidad INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    ubicacion VARCHAR(100),
    proveedor_id INT,
    FOREIGN KEY (proveedor_id) REFERENCES proveedores(id)
);

CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(150),
    telefono VARCHAR(20)
);

CREATE TABLE ventas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha DATE NOT NULL,
    cliente_id INT,
    producto_id INT,
    cantidad INT NOT NULL,
    tipo_compra VARCHAR(20) NOT NULL,
    descuento DECIMAL(10,2),
    total DECIMAL(10,2),
    FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    FOREIGN KEY (producto_id) REFERENCES productos(id)
);

INSERT INTO proveedores (codigo, nombre, direccion, correo, telefono) VALUES
('PROV001', 'TecnoChile Ltda.', 'Av. Central 123, Santiago', 'contacto@tecnochile.cl', '987654321'),
('PROV002', 'ElectroMax S.A.', 'Calle Norte 456, Santiago', 'ventas@electromax.cl', '912345678');

INSERT INTO productos (codigo, descripcion, cantidad, precio, ubicacion, proveedor_id) VALUES
('P001', 'Notebook Lenovo IdeaPad', 10, 549990, 'Bodega A1', 1),
('P002', 'Mouse Logitech Inalámbrico', 35, 12990, 'Bodega B2', 2),
('P003', 'Monitor Samsung 24 pulgadas', 15, 149990, 'Bodega A2', 1);

INSERT INTO clientes (nombre, direccion, telefono) VALUES
('Carlos Di Piazza', 'Santiago Centro', '987111222'),
('María González', 'Maipú', '987333444');

INSERT INTO ventas (fecha, cliente_id, producto_id, cantidad, tipo_compra, descuento, total) VALUES
(CURDATE(), 1, 1, 1, 'En línea', 0, 549990),
(CURDATE(), 2, 2, 3, 'Tienda', 0, 38970),
(CURDATE(), 1, 3, 2, 'En línea', 44997, 254983);
