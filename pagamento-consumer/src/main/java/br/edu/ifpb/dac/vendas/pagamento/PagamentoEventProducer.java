package br.edu.ifpb.dac.vendas.pagamento;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;

@Service
public class PagamentoEventProducer {

    public final AmqpTemplate amqpTemplate;
    public final Logger logger = LoggerFactory.getLogger(PagamentoEventProducer.class);

    public PagamentoEventProducer(AmqpTemplate amqpTemplate) {
        this.amqpTemplate = amqpTemplate;
    }

    public void registrarErroPagamento(PagamentoErroEvent evento) {
        logger.info("Registrando erro no pagamento para a venda: {}", evento.idVenda());
        amqpTemplate.convertAndSend(PagamentoAmqp.REQUEST_EXCHANGE.getValue(), PagamentoAmqp.RESPONSE_ERRO_QUEUE_ROUTING_KEY.getValue(), evento);
    }

    public void registrarSucessoPagamento(PagamentoSucessoEvent evento) {
        logger.info("Registrando pagamento com sucesso para a venda: {}", evento.idVenda());
        amqpTemplate.convertAndSend(PagamentoAmqp.REQUEST_EXCHANGE.getValue(), PagamentoAmqp.RESPONSE_SUCESSO_QUEUE_ROUTING_KEY.getValue(), evento);
    }

}
