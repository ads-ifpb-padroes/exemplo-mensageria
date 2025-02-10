CREATE SEQUENCE IF NOT EXISTS cliente_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE cliente
(
    id    BIGINT NOT NULL,
    nome  VARCHAR(255),
    cpf   VARCHAR(255),
    email VARCHAR(255),
    limite_credito DECIMAL(10, 2),
    CONSTRAINT pk_cliente PRIMARY KEY (id)
);

INSERT INTO cliente (id, nome, cpf, email, limite_credito) VALUES (nextval('cliente_seq'), 'Cliente 1', '111.111.111-11', 'cliente1@gmail.com', 1000.00);
INSERT INTO cliente (id, nome, cpf, email, limite_credito) VALUES (nextval('cliente_seq'), 'Cliente 2', '222.222.222-22', 'cliente2@gmail.com', 2000.00);