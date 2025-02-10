package br.edu.ifpb.dac.vendas.pagamento;

public enum PagamentoAmqp {

    REQUEST_QUEUE("pagamento-request-queue"),
    RESPONSE_SUCESSO_QUEUE("pagamento-response-sucesso-queue"),
    RESPONSE_ERRO_QUEUE("pagamento-response-erro-queue"),

    REQUEST_EXCHANGE("pagamento-exchange"),

    REQUEST_QUEUE_ROUTING_KEY("pagamento.request"),
    RESPONSE_SUCESSO_QUEUE_ROUTING_KEY("pagamento.response.sucesso"),
    RESPONSE_ERRO_QUEUE_ROUTING_KEY("pagamento.response.erro");

    private final String value;

    PagamentoAmqp(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

}
