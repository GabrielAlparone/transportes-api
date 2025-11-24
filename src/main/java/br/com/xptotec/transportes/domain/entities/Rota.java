package br.com.xptotec.transportes.domain.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@Entity
public class Rota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origem;
    private String destino;
    private Integer distanciaTotal;

    @OneToMany(mappedBy = "rota")
    private List<Parada> paradas;
}

