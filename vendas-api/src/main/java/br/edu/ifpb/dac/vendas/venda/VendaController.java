package br.edu.ifpb.dac.vendas.venda;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    @PostMapping
    public ResponseEntity<VendaResponseDTO> registrarVenda(@RequestBody VendaRequestDTO vendaRequestDTO) {
        Venda vendaRegistrada = vendaService.registrarVenda(vendaRequestDTO);
        VendaResponseDTO vendaResponseDTO = new VendaResponseDTO(vendaRegistrada.getId(), LocalDateTime.now(),
                "Venda registrada com sucesso", vendaRegistrada.getCliente(), vendaRegistrada.getProdutos());
        return ResponseEntity.ok(vendaResponseDTO);
    }

}
