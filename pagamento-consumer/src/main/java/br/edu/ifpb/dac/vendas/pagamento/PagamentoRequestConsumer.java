package br.edu.ifpb.dac.vendas.pagamento;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class PagamentoRequestConsumer {

    private Logger logger = LoggerFactory.getLogger(PagamentoRequestConsumer.class);

    private final PagamentoService pagamentoService;

    public PagamentoRequestConsumer(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    @RabbitListener(queues = {"pagamento-request-queue"})
    public void processarPagamento(@Payload Message<VendaRegistradaEvent> mensagem) {
        VendaRegistradaEvent vendaRegistradaEvent = mensagem.getPayload();
        logger.info("Mensagem recebida em PagamentoConsumer: {}", vendaRegistradaEvent);
        pagamentoService.processarPagamento(vendaRegistradaEvent);
    }

}
