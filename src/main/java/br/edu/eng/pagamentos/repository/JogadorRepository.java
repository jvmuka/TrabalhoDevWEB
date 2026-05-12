package br.edu.eng.pagamentos.repository;

import br.edu.eng.pagamentos.model.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JogadorRepository extends JpaRepository<Jogador, Integer> {
    Optional<Jogador> findByEmail(String email);
    boolean existsByEmail(String email);
}
