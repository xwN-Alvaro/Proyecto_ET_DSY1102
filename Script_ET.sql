CREATE DATABASE IF NOT EXISTS `centro-hidraulico`;

USE `centro-hidraulico`;

CREATE TABLE IF NOT EXISTS componente_hidraulico (
    codigo VARCHAR(30) NOT NULL,
    tipo_componente VARCHAR(40) NOT NULL,
    marca_vehiculo VARCHAR(80) NOT NULL,
    tipo_aceite VARCHAR(30) NOT NULL,
    anio_modelo INT NOT NULL,
    estado VARCHAR(40) NOT NULL,
    con_iva TINYINT(1) NOT NULL DEFAULT 0,
    cantidad_piezas INT NOT NULL,
    caracteristica_extra TINYINT(1) NOT NULL DEFAULT 0,
    rut_cliente VARCHAR(20) NOT NULL,
    nombre_cliente VARCHAR(120) NOT NULL,
    telefono_cliente VARCHAR(30) NOT NULL,
    PRIMARY KEY (codigo)
)