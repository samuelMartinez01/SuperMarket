
-- =====================================================
-- DDL FINAL CONSOLIDADO - SISTEMA DE VENTAS (POSTGRESQL)
-- =====================================================

CREATE EXTENSION IF NOT EXISTS pg_trgm;

-- ROLES
CREATE TABLE roles (
    id_rol SERIAL PRIMARY KEY,
    nombre_rol VARCHAR(30) UNIQUE NOT NULL
);

INSERT INTO roles (nombre_rol) VALUES ('admin'), ('cajero');

-- USUARIOS
CREATE TABLE usuarios (
    id_usuario SERIAL PRIMARY KEY,
    nombre_completo VARCHAR(150) NOT NULL,
    usuario_login VARCHAR(50) UNIQUE NOT NULL,
    id_rol INT NOT NULL REFERENCES roles(id_rol)
);

-- CATEGORÍAS
CREATE TABLE categorias (
    id_categoria SERIAL PRIMARY KEY,
    nombre_categoria VARCHAR(100) NOT NULL UNIQUE
);

-- PRODUCTOS
CREATE TABLE productos (
    id_producto BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(200) NOT NULL,
    precio_venta DECIMAL(12,2) NOT NULL CHECK (precio_venta >= 0),
    stock_actual INT NOT NULL CHECK (stock_actual >= 0),
    es_favorito BOOLEAN DEFAULT FALSE,
    id_categoria INT REFERENCES categorias(id_categoria) ON DELETE SET NULL
);

-- CONTROL ANUAL DE TICKETS
CREATE TABLE control_ticket_anual (
    anio INT PRIMARY KEY,
    secuencia INT NOT NULL DEFAULT 0
);

-- VENTAS
CREATE TABLE ventas (
    id_venta BIGSERIAL PRIMARY KEY,
    numero_ticket VARCHAR(30) UNIQUE,
    fecha_hora TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    id_usuario INT NOT NULL REFERENCES usuarios(id_usuario) ON DELETE RESTRICT,
    metodo_pago VARCHAR(50) NOT NULL,
    monto_recibido DECIMAL(12,2) NOT NULL CHECK (monto_recibido >= 0),
    total_venta DECIMAL(12,2) NOT NULL CHECK (total_venta >= 0),
    cambio_entregado DECIMAL(12,2)
        GENERATED ALWAYS AS (monto_recibido - total_venta) STORED,
    estado VARCHAR(15) NOT NULL DEFAULT 'activa'
        CHECK (estado IN ('activa','anulada'))
);

-- FUNCIÓN Y TRIGGER: GENERAR TICKET
CREATE OR REPLACE FUNCTION fn_generar_ticket()
RETURNS TRIGGER AS $$
DECLARE
    anio_actual INT := EXTRACT(YEAR FROM CURRENT_DATE);
    nuevo_valor INT;
BEGIN
    INSERT INTO control_ticket_anual (anio)
    VALUES (anio_actual)
    ON CONFLICT (anio) DO NOTHING;

    UPDATE control_ticket_anual
    SET secuencia = secuencia + 1
    WHERE anio = anio_actual
    RETURNING secuencia INTO nuevo_valor;

    NEW.numero_ticket :=
        'TR-' || anio_actual || '-' ||
        LPAD(nuevo_valor::TEXT, 6, '0');

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER tr_generar_ticket
BEFORE INSERT ON ventas
FOR EACH ROW
EXECUTE FUNCTION fn_generar_ticket();

-- DETALLE DE VENTA
CREATE TABLE detalle_venta (
    id_detalle BIGSERIAL PRIMARY KEY,
    id_venta BIGINT NOT NULL REFERENCES ventas(id_venta) ON DELETE CASCADE,
    id_producto BIGINT NOT NULL REFERENCES productos(id_producto) ON DELETE RESTRICT,
    cantidad INT NOT NULL CHECK (cantidad > 0),
    precio_unitario_momento DECIMAL(12,2) NOT NULL CHECK (precio_unitario_momento >= 0)
);

-- FUNCIÓN Y TRIGGER: DESCONTAR STOCK
CREATE OR REPLACE FUNCTION fn_descontar_stock()
RETURNS TRIGGER AS $$
DECLARE
    stock_disponible INT;
BEGIN
    SELECT stock_actual
    INTO stock_disponible
    FROM productos
    WHERE id_producto = NEW.id_producto
    FOR UPDATE;

    IF stock_disponible < NEW.cantidad THEN
        RAISE EXCEPTION
            'Stock insuficiente. Producto %, disponible %, solicitado %',
            NEW.id_producto, stock_disponible, NEW.cantidad;
    END IF;

    UPDATE productos
    SET stock_actual = stock_actual - NEW.cantidad
    WHERE id_producto = NEW.id_producto;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER tr_descontar_stock
BEFORE INSERT ON detalle_venta
FOR EACH ROW
EXECUTE FUNCTION fn_descontar_stock();

-- FUNCIÓN Y TRIGGER: REVERTIR STOCK AL ANULAR
CREATE OR REPLACE FUNCTION fn_revertir_stock()
RETURNS TRIGGER AS $$
BEGIN
    IF OLD.estado = 'activa' AND NEW.estado = 'anulada' THEN
        UPDATE productos p
        SET stock_actual = stock_actual + dv.cantidad
        FROM detalle_venta dv
        WHERE dv.id_producto = p.id_producto
          AND dv.id_venta = NEW.id_venta;
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER tr_revertir_stock_anulacion
AFTER UPDATE OF estado ON ventas
FOR EACH ROW
EXECUTE FUNCTION fn_revertir_stock();

-- AUDITORÍA
CREATE TABLE auditoria_ventas (
    id_log BIGSERIAL PRIMARY KEY,
    id_venta BIGINT,
    accion VARCHAR(10),
    usuario_bd TEXT DEFAULT current_user,
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE OR REPLACE FUNCTION fn_auditar_ventas()
RETURNS TRIGGER AS $$
BEGIN
    INSERT INTO auditoria_ventas (id_venta, accion)
    VALUES (
        COALESCE(NEW.id_venta, OLD.id_venta),
        TG_OP
    );
    RETURN COALESCE(NEW, OLD);
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER tr_auditoria_ventas
AFTER INSERT OR UPDATE OR DELETE ON ventas
FOR EACH ROW
EXECUTE FUNCTION fn_auditar_ventas();

-- FACTURAS
CREATE TABLE facturas (
    id_factura BIGSERIAL PRIMARY KEY,
    id_venta BIGINT NOT NULL REFERENCES ventas(id_venta),
    numero_fiscal VARCHAR(40) UNIQUE NOT NULL,
    estado VARCHAR(15) NOT NULL CHECK (estado IN ('emitida','anulada')),
    fecha_emision TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- CONFIGURACIÓN
CREATE TABLE configuracion_sistema (
    clave VARCHAR(50) PRIMARY KEY,
    valor TEXT NOT NULL
);

-- VISTAS
CREATE VIEW vw_ventas_diarias AS
SELECT
    DATE(fecha_hora) AS fecha,
    COUNT(*) AS total_ventas,
    ROUND(SUM(total_venta), 2) AS monto_total
FROM ventas
WHERE estado = 'activa'
GROUP BY DATE(fecha_hora);

CREATE VIEW vw_ventas_por_usuario AS
SELECT
    u.nombre_completo,
    COUNT(v.id_venta) AS total_ventas,
    ROUND(SUM(v.total_venta), 2) AS monto_total
FROM ventas v
JOIN usuarios u ON u.id_usuario = v.id_usuario
WHERE v.estado = 'activa'
GROUP BY u.nombre_completo;

CREATE VIEW vw_productos_mas_vendidos AS
SELECT
    p.nombre,
    SUM(dv.cantidad) AS cantidad_vendida,
    ROUND(SUM(dv.cantidad * dv.precio_unitario_momento), 2) AS total_generado
FROM detalle_venta dv
JOIN productos p ON p.id_producto = dv.id_producto
JOIN ventas v ON v.id_venta = dv.id_venta
WHERE v.estado = 'activa'
GROUP BY p.nombre
ORDER BY cantidad_vendida DESC;

-- ÍNDICES
CREATE INDEX idx_ventas_fecha ON ventas(fecha_hora);
CREATE INDEX idx_ventas_ticket ON ventas(numero_ticket);
CREATE INDEX idx_productos_nombre ON productos USING gin (nombre gin_trgm_ops);
CREATE INDEX idx_detalle_venta_venta ON detalle_venta(id_venta);
CREATE INDEX idx_detalle_venta_producto ON detalle_venta(id_producto);
