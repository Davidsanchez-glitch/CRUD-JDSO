CREATE DATABASE tienda;
USE tienda;

CREATE TABLE productos (
    ID_Producto INT AUTO_INCREMENT PRIMARY KEY,
    Nombre_Producto VARCHAR(100) NOT NULL,
    Descripcion_Producto TEXT,
    Cantidad INT NOT NULL DEFAULT 0
);


USE tienda;

CREATE TABLE usuarios (
    ID_Usuario INT AUTO_INCREMENT PRIMARY KEY,
    Nombre VARCHAR(100) NOT NULL UNIQUE,
    Contrasena VARCHAR(255) NOT NULL
);

-- Creamos el usuario con el que vas a entrar
INSERT INTO usuarios (Nombre, Contrasena) VALUES ('admin', '1234');

