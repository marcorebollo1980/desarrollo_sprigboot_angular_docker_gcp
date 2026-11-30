-- Tabla de autores
CREATE TABLE autores (
    id           BIGSERIAL PRIMARY KEY,
    nombre       VARCHAR(100) NOT NULL,
    apellido     VARCHAR(100) NOT NULL,
    nacionalidad VARCHAR(80)
);

-- Tabla de categorías
CREATE TABLE categorias (
    id     BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL UNIQUE
);

-- Tabla de libros
CREATE TABLE libros (
    id               BIGSERIAL PRIMARY KEY,
    titulo           VARCHAR(200)  NOT NULL,
    isbn             VARCHAR(20)   NOT NULL UNIQUE,
    anio_publicacion INTEGER       CHECK (anio_publicacion BETWEEN 1000 AND 2100),
    editorial        VARCHAR(120),
    precio           NUMERIC(10,2) NOT NULL CHECK (precio >= 0),
    stock            INTEGER       NOT NULL DEFAULT 0 CHECK (stock >= 0),
    autor_id         BIGINT        NOT NULL REFERENCES autores(id),
    categoria_id     BIGINT        NOT NULL REFERENCES categorias(id),
    created_at       TIMESTAMP     NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_libros_titulo    ON libros (LOWER(titulo));
CREATE INDEX idx_libros_autor     ON libros (autor_id);
CREATE INDEX idx_libros_categoria ON libros (categoria_id);