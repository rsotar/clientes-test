CREATE TABLE IF NOT EXISTS public.clientes (
    id SERIAL NOT NULL PRIMARY KEY,
    nombre VARCHAR NOT NULL,
    apellido VARCHAR NOT NULL,
    celular VARCHAR NOT NULL,
    email VARCHAR NOT NULL,
    cuit VARCHAR NOT NULL,
    razon_social VARCHAR
);

