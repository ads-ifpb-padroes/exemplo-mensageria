CREATE SEQUENCE IF NOT EXISTS pagamento_seq START WITH 1 INCREMENT BY 50;

CREATE TABLE pagamento
(
    id             BIGINT NOT NULL,
    id_venda       BIGINT,
    data_pagamento TIMESTAMP WITHOUT TIME ZONE,
    valor          DECIMAL,
    CONSTRAINT pk_pagamento PRIMARY KEY (id)
);