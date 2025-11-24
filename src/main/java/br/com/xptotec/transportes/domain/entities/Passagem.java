
package br.com.xptotec.transportes.domain.entities;
import jakarta.persistence.*; import lombok.Data;
import br.com.xptotec.transportes.domain.enums.TipoPagamento;

@Entity
@Data
public class Passagem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Passageiro passageiro;

    @ManyToOne
    private Viagem viagem;

    private Integer trechoOrigemKm;
    private Integer trechoDestinoKm;

    private Double preco;

    @Enumerated(EnumType.STRING)
    private TipoPagamento tipoPagamento;

    private Boolean viaInternet;
}

