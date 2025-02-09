package br.edu.ifpb.dac.pagamento;

import br.edu.ifpb.dac.pagamento.model.Pagamento;
import br.edu.ifpb.dac.pagamento.model.PagamentoRepository;
import br.edu.ifpb.dac.vendas.pagamento.VendaRegistradaEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PagamentoService {

    private final Logger logger = LoggerFactory.getLogger(PagamentoService.class);

    private final PagamentoRepository pagamentoRepository;

    public PagamentoService(PagamentoRepository pagamentoRepository) {
        this.pagamentoRepository = pagamentoRepository;
    }

    @Transactional
    public void processarPagamento(VendaRegistradaEvent vendaRegistradaEvent) {
        Pagamento pagamento = new Pagamento();
        BigDecimal limiteDisponivel = pagamentoRepository.getLimiteDisponivelCliente(vendaRegistradaEvent.idCliente());


        pagamento.setIdVenda(vendaRegistradaEvent.idVenda());
        pagamento.setValor(vendaRegistradaEvent.valorTotal());
        pagamento.setDataPagamento(LocalDateTime.now());

        boolean temLimiteDisponivel = limiteDisponivel.compareTo(vendaRegistradaEvent.valorTotal()) >= 0;
        if (temLimiteDisponivel) {
            pagamento.setStatus(Pagamento.Status.APROVADO);
        } else if (!temLimiteDisponivel && limiteDisponivel.compareTo(BigDecimal.ZERO) > 0) {
            pagamento.setStatus(Pagamento.Status.PENDENTE);
        } else {
            pagamento.setStatus(Pagamento.Status.REJEITADO);
        }
        pagamentoRepository.save(pagamento);
        pagamentoRepository.alterarLimiteCliente(vendaRegistradaEvent.idCliente(), vendaRegistradaEvent.valorTotal());
    }

}
