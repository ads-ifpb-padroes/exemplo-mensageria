package br.edu.ifpb.dac.vendas.pagamento;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class PagamentoService {

    private final Logger logger = LoggerFactory.getLogger(PagamentoService.class);

    private final PagamentoEventProducer eventProducer;
    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoEventProducer eventProducer, PagamentoRepository pagamentoRepository) {
        this.eventProducer = eventProducer;
        this.pagamentoRepository = pagamentoRepository;
    }

    @Transactional
    public void processarPagamento(VendaRegistradaEvent vendaRegistradaEvent) {
        Pagamento pagamento = new Pagamento();

        pagamento.setIdVenda(vendaRegistradaEvent.idVenda());
        pagamento.setValor(vendaRegistradaEvent.valorTotal());
        pagamento.setDataPagamento(LocalDateTime.now());

        pagamentoRepository.save(pagamento);
//        eventProducer.registrarSucessoPagamento(new PagamentoSucessoEvent(vendaRegistradaEvent.idVenda()));
        eventProducer.registrarErroPagamento(new PagamentoErroEvent(vendaRegistradaEvent.idVenda(), "Pagamento não foi concluído para a venda"));

    }

}
