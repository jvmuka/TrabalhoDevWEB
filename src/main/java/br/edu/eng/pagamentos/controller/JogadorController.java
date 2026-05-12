package br.edu.eng.pagamentos.controller;

import br.edu.eng.pagamentos.dto.PagamentoResponseDTO;
import br.edu.eng.pagamentos.model.Jogador;
import br.edu.eng.pagamentos.service.JogadorService;
import br.edu.eng.pagamentos.service.PagamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/jogadores")
public class JogadorController {

    @Autowired
    private JogadorService jogadorService;

    @Autowired
    private PagamentoService pagamentoService;

    @GetMapping
    public ResponseEntity<List<Jogador>> listarTodos() {
        return ResponseEntity.ok(jogadorService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jogador> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(jogadorService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Jogador> criar(@Valid @RequestBody Jogador jogador) {
        Jogador salvo = jogadorService.salvar(jogador);
        URI uri = URI.create("/api/jogadores/" + salvo.getCodJogador());
        return ResponseEntity.created(uri).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Jogador> atualizar(@PathVariable Integer id,
                                             @Valid @RequestBody Jogador jogador) {
        return ResponseEntity.ok(jogadorService.atualizar(id, jogador));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        jogadorService.deletar(id);
    }

    @GetMapping("/{id}/pagamentos")
    public ResponseEntity<List<PagamentoResponseDTO>> listarPagamentos(@PathVariable Integer id) {
        List<PagamentoResponseDTO> lista = pagamentoService.listarPorJogador(id)
                .stream()
                .map(PagamentoResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(lista);
    }
}
