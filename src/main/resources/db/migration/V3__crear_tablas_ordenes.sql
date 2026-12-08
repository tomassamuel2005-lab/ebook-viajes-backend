CREATE TABLE ordenes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    usuario_email VARCHAR(150) NOT NULL,
    nombre_cliente VARCHAR(150) NOT NULL,
    total DECIMAL(10, 2) NOT NULL,
    estado VARCHAR(30) NOT NULL DEFAULT 'PAGADA',
    fecha_compra DATETIME(6) NOT NULL,
    PRIMARY KEY (id)
);

CREATE TABLE detalle_ordenes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    orden_id BIGINT NOT NULL,
    ebook_id BIGINT NOT NULL,
    titulo_ebook VARCHAR(150) NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_detalle_orden FOREIGN KEY (orden_id) REFERENCES ordenes(id) ON DELETE CASCADE
);