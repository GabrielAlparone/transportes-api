
package br.com.xptotec.transportes.domain.entities;
import jakarta.persistence.*; import lombok.Data;
import java.time.LocalDateTime; import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity @Data
public class Viagem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @ManyToOne private Rota rota;
 @ManyToOne private Onibus onibus;
 @ManyToOne private Motorista motoristaAtual;
 private LocalDateTime horarioPartida;
 @OneToMany(mappedBy="viagem", cascade=CascadeType.ALL)
 @JsonIgnore
 private List<Assento> assentos;
}
