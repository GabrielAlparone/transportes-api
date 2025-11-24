package br.com.xptotec.transportes.domain.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Assento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer numero;

    @ManyToOne
    @JoinColumn(name = "viagem_id")   // <-- ESSENCIAL
    private Viagem viagem;

    @ManyToOne
    @JoinColumn(name = "passageiro_id") // <-- bom colocar também
    private Passageiro passageiro;
}

