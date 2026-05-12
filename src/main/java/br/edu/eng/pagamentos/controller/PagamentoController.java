package br.edu.eng.pagamentos.controller;

import br.edu.eng.pagamentos.dto.PagamentoRequestDTO;
import br.edu.eng.pagamentos.dto.PagamentoResponseDTO;
import br.edu.eng.pagamentos.model.Pagamento;
import br.edu.eng.pagamentos.service.PagamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoController {

    @Autowired
    private PagamentoService pagamentoService;

    @GetMapping
    public ResponseEntity<List<PagamentoResponseDTO>> listarTodos() {
        List<PagamentoResponseDTO> lista = pagamentoService.listarTodos()
                .stream()
                .map(PagamentoResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> buscarPorId(@PathVariable Integer id) {
        Pagamento p = pagamentoService.buscarPorId(id);
        return ResponseEntity.ok(PagamentoResponseDTO.fromEntity(p));
    }

    @PostMapping
    public ResponseEntity<PagamentoResponseDTO> criar(@Valid @RequestBody PagamentoRequestDTO dto) {
        Pagamento salvo = pagamentoService.criar(dto);
        URI uri = URI.create("/api/pagamentos/" + salvo.getCodPagamento());
        return ResponseEntity.created(uri).body(PagamentoResponseDTO.fromEntity(salvo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagamentoResponseDTO> atualizar(@PathVariable Integer id,
                                                          @Valid @RequestBody PagamentoRequestDTO dto) {
        Pagamento atualizado = pagamentoService.atualizar(id, dto);
        return ResponseEntity.ok(PagamentoResponseDTO.fromEntity(atualizado));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        pagamentoService.deletar(id);
    }
}
