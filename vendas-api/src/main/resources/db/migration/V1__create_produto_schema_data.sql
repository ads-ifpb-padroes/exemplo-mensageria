CREATE SEQUENCE IF NOT EXISTS produto_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE produto
(
    id    BIGINT NOT NULL,
    nome  VARCHAR(255),
    preco DECIMAL,
    CONSTRAINT pk_produto PRIMARY KEY (id)
);

INSERT INTO produto (id, nome, preco) VALUES (nextval('produto_seq'), 'Produto 1', 10.0);
INSERT INTO produto (id, nome, preco) VALUES (nextval('produto_seq'), 'Produto 2', 20.0);
INSERT INTO produto (id, nome, preco) VALUES (nextval('produto_seq'), 'Produto 3', 30.0);