package br.edu.ifpb.dac.vendas.pagamento;

import br.edu.ifpb.dac.vendas.venda.VendaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class PagamentoResponseConsumer {

    private final VendaService vendaService;
    private Logger logger = LoggerFactory.getLogger(PagamentoResponseConsumer.class);

    public PagamentoResponseConsumer(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @RabbitListener(queues = {"pagamento-response-sucesso-queue"})
    public void processarPagamentoSucesso(@Payload Message<PagamentoSucessoEvent> evento) {
        logger.info("Recebendo pagamento com sucesso");
        PagamentoSucessoEvent payload = evento.getPayload();
        vendaService.confirmarVenda(payload.idVenda());
    }

    @RabbitListener(queues = {"pagamento-response-erro-queue"})
    public void processarPagamentoErro(@Payload Message<PagamentoErroEvent> evento) {
        logger.info("Recebendo pagamento com erro");
        PagamentoErroEvent payload = evento.getPayload();
        logger.error("Pagamento não aprovado: {}" + payload.mensagem());
        vendaService.cancelarVenda(payload.idVenda());
    }

}
