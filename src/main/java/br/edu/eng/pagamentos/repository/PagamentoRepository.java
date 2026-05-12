package br.edu.eng.pagamentos.repository;

import br.edu.eng.pagamentos.model.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagamentoRepository extends JpaRepository<Pagamento, Integer> {
    List<Pagamento> findByJogadorCodJogador(Integer codJogador);
    List<Pagamento> findByAnoAndMes(Short ano, Byte mes);
    List<Pagamento> findByJogadorCodJogadorAndAno(Integer codJogador, Short ano);
}
