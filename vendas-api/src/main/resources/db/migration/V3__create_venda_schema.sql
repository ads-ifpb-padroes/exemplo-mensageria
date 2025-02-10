CREATE SEQUENCE IF NOT EXISTS venda_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE venda
(
    id         BIGINT NOT NULL,
    cliente_id BIGINT,
    CONSTRAINT pk_venda PRIMARY KEY (id)
);

CREATE TABLE venda_produtos
(
    venda_id    BIGINT NOT NULL,
    produtos_id BIGINT NOT NULL
);

ALTER TABLE venda
    ADD CONSTRAINT fk_venda_on_cliente FOREIGN KEY (cliente_id) REFERENCES cliente (id);

ALTER TABLE venda_produtos
    ADD CONSTRAINT fk_venpro_on_produto FOREIGN KEY (produtos_id) REFERENCES produto (id);

ALTER TABLE venda_produtos
    ADD CONSTRAINT fk_venpro_on_venda FOREIGN KEY (venda_id) REFERENCES venda (id);