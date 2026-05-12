package br.edu.eng.pagamentos.service;

import br.edu.eng.pagamentos.exception.ResourceNotFoundException;
import br.edu.eng.pagamentos.model.Jogador;
import br.edu.eng.pagamentos.repository.JogadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogadorService {

    @Autowired
    private JogadorRepository jogadorRepository;

    public List<Jogador> listarTodos() {
        return jogadorRepository.findAll();
    }

    public Jogador buscarPorId(Integer id) {
        return jogadorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Jogador não encontrado com id: " + id));
    }

    public Jogador salvar(Jogador jogador) {
        if (jogador.getCodJogador() == null
                && jogadorRepository.existsByEmail(jogador.getEmail())) {
            throw new IllegalArgumentException(
                    "Já existe um jogador cadastrado com o email: " + jogador.getEmail());
        }
        return jogadorRepository.save(jogador);
    }

    public Jogador atualizar(Integer id, Jogador dados) {
        Jogador existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setEmail(dados.getEmail());
        existente.setDataNasc(dados.getDataNasc());
        return jogadorRepository.save(existente);
    }

    public void deletar(Integer id) {
        Jogador jogador = buscarPorId(id);
        jogadorRepository.delete(jogador);
    }
}
