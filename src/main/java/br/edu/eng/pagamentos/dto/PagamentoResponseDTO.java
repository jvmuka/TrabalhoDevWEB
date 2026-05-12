package br.edu.eng.pagamentos.dto;

import br.edu.eng.pagamentos.model.Pagamento;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PagamentoResponseDTO {

    private Integer codPagamento;
    private Short ano;
    private Byte mes;
    private BigDecimal valor;
    private Integer codJogador;
    private String nomeJogador;

    public static PagamentoResponseDTO fromEntity(Pagamento p) {
        return new PagamentoResponseDTO(
                p.getCodPagamento(),
                p.getAno(),
                p.getMes(),
                p.getValor(),
                p.getJogador() != null ? p.getJogador().getCodJogador() : null,
                p.getJogador() != null ? p.getJogador().getNome() : null
        );
    }
}
