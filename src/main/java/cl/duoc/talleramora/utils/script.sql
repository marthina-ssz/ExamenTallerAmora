CREATE DATABASE taller_amora;

USE taller_amora;

CREATE TABLE taller_amora.cliente(

    rut_cliente VARCHAR(13) NOT NULL,
    nombre VARCHAR(50) NOT NULL,
    p_apellido VARCHAR(50) NOT NULL,
    s_apellido VARCHAR(50) NOT NULL,
    telefono INT NOT NULL,

    CONSTRAINT cliente_pk PRIMARY KEY (rut_cliente)
);

CREATE TABLE taller_amora.zapato(
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    talla INT NOT NULL,
    color VARCHAR(50) NOT NULL,
    fecha_entrada DATE NOT NULL,
    fecha_salida DATE NULL,
    tipo_dano VARCHAR(50) NOT NULL,
    estado VARCHAR(50) NOT NULL,
    tipo_zapato VARCHAR(50) NOT NULL,


    cm_altura INTEGER NULL,
    tiene_plataforma BOOLEAN NULL,
    es_abierto BOOLEAN NULL,

    tipo_zapatilla VARCHAR(50) NULL,
    pisada VARCHAR(50) NULL,

    rut_cliente VARCHAR(13) NOT NULL,
    precio DOUBLE NUll,

    CONSTRAINT zapato_cliente_fk FOREIGN KEY (rut_cliente) REFERENCES taller_amora.cliente(rut_cliente)
);