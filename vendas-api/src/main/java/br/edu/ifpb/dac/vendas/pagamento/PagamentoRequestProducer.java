package br.edu.ifpb.dac.vendas.pagamento;

import br.edu.ifpb.dac.vendas.venda.Venda;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;

@Service
public class PagamentoRequestProducer {

    public final AmqpTemplate amqpTemplate;
    public final Logger logger = LoggerFactory.getLogger(PagamentoRequestProducer.class);

    public PagamentoRequestProducer(AmqpTemplate amqpTemplate) {
        this.amqpTemplate = amqpTemplate;
    }

    public void registrarVendaParaPagamento(Venda venda) {
        logger.info("Enviando mensagem para o pagamento: {}", venda);
        VendaRegistradaEvent vendaRegistradaEvent =
                new VendaRegistradaEvent(venda.getId(), venda.getCliente().getId(), venda.getValorTotal());
        amqpTemplate.convertAndSend(
                PagamentoAmqp.REQUEST_EXCHANGE.getValue(),
                PagamentoAmqp.REQUEST_QUEUE_ROUTING_KEY.getValue(),
                vendaRegistradaEvent
        );
    }

}
