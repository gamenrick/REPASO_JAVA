-- Elimina la base de datos si ya existe (opcional, útil para pruebas)
DROP DATABASE IF EXISTS sistema_ventas;

-- Crea la base de datos
CREATE DATABASE sistema_ventas;

-- Selecciona la base de datos para trabajar
USE sistema_ventas;

-- Tabla que almacena la información de los clientes
CREATE TABLE clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY, -- Identificador único
    nombre VARCHAR(100) NOT NULL,               -- Nombre del cliente
    correo VARCHAR(100) NOT NULL UNIQUE,        -- Correo único
    telefono VARCHAR(15),                       -- Teléfono
    fecha_registro DATE DEFAULT CURRENT_DATE    -- Fecha de registro automática
);

-- Tabla de empleados que realizan las ventas
CREATE TABLE empleados (
    id_empleado INT AUTO_INCREMENT PRIMARY KEY, -- Identificador único
    nombre VARCHAR(100) NOT NULL,                -- Nombre del empleado
    puesto VARCHAR(50),                          -- Puesto de trabajo
    salario DECIMAL(10,2) CHECK (salario > 0)    -- Salario con validación
);

-- Tabla de productos disponibles para la venta
CREATE TABLE productos (
    id_producto INT AUTO_INCREMENT PRIMARY KEY, -- Identificador único
    nombre VARCHAR(100) NOT NULL,                -- Nombre del producto
    precio DECIMAL(10,2) NOT NULL CHECK (precio > 0), -- Precio válido
    stock INT NOT NULL CHECK (stock >= 0)        -- Stock no negativo
);

-- Tabla principal de ventas
CREATE TABLE ventas (
    id_venta INT AUTO_INCREMENT PRIMARY KEY, -- Identificador de la venta
    id_cliente INT NOT NULL,                  -- Cliente que compra
    id_empleado INT NOT NULL,                 -- Empleado que vende
    fecha_venta DATETIME DEFAULT CURRENT_TIMESTAMP, -- Fecha automática
    total DECIMAL(10,2) NOT NULL,              -- Total de la venta

    -- Llaves foráneas
    FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente),
    FOREIGN KEY (id_empleado) REFERENCES empleados(id_empleado)
);

-- Tabla intermedia entre ventas y productos
CREATE TABLE detalle_venta (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY, -- Identificador del detalle
    id_venta INT NOT NULL,                     -- Venta asociada
    id_producto INT NOT NULL,                  -- Producto vendido
    cantidad INT NOT NULL CHECK (cantidad > 0),-- Cantidad vendida
    precio_unitario DECIMAL(10,2) NOT NULL,    -- Precio al momento de venta

    -- Llaves foráneas
    FOREIGN KEY (id_venta) REFERENCES ventas(id_venta),
    FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
);

INSERT INTO clientes (nombre, correo, telefono) VALUES
('Juan Pérez', 'juan@mail.com', '5551112222'),
('Ana López', 'ana@mail.com', '5553334444');

INSERT INTO empleados (nombre, puesto, salario) VALUES
('Carlos Ramírez', 'Vendedor', 12000),
('Laura Gómez', 'Gerente', 18000);

INSERT INTO productos (nombre, precio, stock) VALUES
('Laptop', 15000, 10),
('Mouse', 250, 50),
('Teclado', 450, 30);

-- Inserta una venta
INSERT INTO ventas (id_cliente, id_empleado, total)
VALUES (1, 1, 15700);

-- Detalle de los productos vendidos
INSERT INTO detalle_venta (id_venta, id_producto, cantidad, precio_unitario) VALUES
(1, 1, 1, 15000),
(1, 2, 2, 250);

SELECT v.id_venta, c.nombre AS cliente, e.nombre AS empleado, v.total
FROM ventas v
JOIN clientes c ON v.id_cliente = c.id_cliente
JOIN empleados e ON v.id_empleado = e.id_empleado;

SELECT e.nombre, SUM(v.total) AS total_vendido
FROM empleados e
JOIN ventas v ON e.id_empleado = v.id_empleado
GROUP BY e.nombre;

-- Vista para consultar rápidamente ventas resumidas
CREATE VIEW vista_resumen_ventas AS
SELECT v.id_venta, c.nombre AS cliente, v.fecha_venta, v.total
FROM ventas v
JOIN clientes c ON v.id_cliente = c.id_cliente;

DELIMITER //

-- Procedimiento para registrar una venta
CREATE PROCEDURE registrar_venta(
    IN p_cliente INT,
    IN p_empleado INT,
    IN p_total DECIMAL(10,2)
)
BEGIN
    INSERT INTO ventas (id_cliente, id_empleado, total)
    VALUES (p_cliente, p_empleado, p_total);
END //

DELIMITER ;

DELIMITER //

-- Trigger que actualiza el stock después de una venta
CREATE TRIGGER actualizar_stock
AFTER INSERT ON detalle_venta
FOR EACH ROW
BEGIN
    UPDATE productos
    SET stock = stock - NEW.cantidad
    WHERE id_producto = NEW.id_producto;
END //

DELIMITER ;

DELIMITER //

-- Trigger que actualiza el stock después de una venta
CREATE TRIGGER actualizar_stock
AFTER INSERT ON detalle_venta
FOR EACH ROW
BEGIN
    UPDATE productos
    SET stock = stock - NEW.cantidad
    WHERE id_producto = NEW.id_producto;
END //

DELIMITER ;
