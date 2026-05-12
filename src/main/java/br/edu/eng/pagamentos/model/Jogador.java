package br.edu.eng.pagamentos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jogador")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Jogador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_jogador")
    private Integer codJogador;

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 60, message = "O nome deve ter no máximo 60 caracteres")
    @Column(name = "nome", length = 60, nullable = false)
    private String nome;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "Email inválido")
    @Size(max = 60, message = "O email deve ter no máximo 60 caracteres")
    @Column(name = "email", length = 60, nullable = false)
    private String email;

    @NotNull(message = "A data de nascimento é obrigatória")
    @Column(name = "datanasc", nullable = false)
    private LocalDate dataNasc;

    @JsonIgnore
    @OneToMany(mappedBy = "jogador", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pagamento> pagamentos = new ArrayList<>();
}
