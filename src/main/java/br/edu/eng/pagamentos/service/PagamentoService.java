package br.edu.eng.pagamentos.service;

import br.edu.eng.pagamentos.dto.PagamentoRequestDTO;
import br.edu.eng.pagamentos.exception.ResourceNotFoundException;
import br.edu.eng.pagamentos.model.Jogador;
import br.edu.eng.pagamentos.model.Pagamento;
import br.edu.eng.pagamentos.repository.PagamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagamentoService {

    @Autowired
    private PagamentoRepository pagamentoRepository;

    @Autowired
    private JogadorService jogadorService;

    public List<Pagamento> listarTodos() {
        return pagamentoRepository.findAll();
    }

    public Pagamento buscarPorId(Integer id) {
        return pagamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Pagamento não encontrado com id: " + id));
    }

    public List<Pagamento> listarPorJogador(Integer codJogador) {
        // garante que o jogador existe (lança 404 caso contrário)
        jogadorService.buscarPorId(codJogador);
        return pagamentoRepository.findByJogadorCodJogador(codJogador);
    }

    public Pagamento criar(PagamentoRequestDTO dto) {
        Jogador jogador = jogadorService.buscarPorId(dto.getCodJogador());
        Pagamento pagamento = new Pagamento();
        pagamento.setAno(dto.getAno());
        pagamento.setMes(dto.getMes());
        pagamento.setValor(dto.getValor());
        pagamento.setJogador(jogador);
        return pagamentoRepository.save(pagamento);
    }

    public Pagamento atualizar(Integer id, PagamentoRequestDTO dto) {
        Pagamento existente = buscarPorId(id);
        Jogador jogador = jogadorService.buscarPorId(dto.getCodJogador());
        existente.setAno(dto.getAno());
        existente.setMes(dto.getMes());
        existente.setValor(dto.getValor());
        existente.setJogador(jogador);
        return pagamentoRepository.save(existente);
    }

    public void deletar(Integer id) {
        Pagamento pagamento = buscarPorId(id);
        pagamentoRepository.delete(pagamento);
    }
}
