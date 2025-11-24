package br.com.xptotec.transportes.domain.entities;

import jakarta.persistence.*;

@Entity
public class Motorista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer horasDirigidas;
    private Integer kmDesdeTroca;
    private Boolean disponivel;
    private Integer horasDescanso;

    // -------------------------------
    // CONSTRUTOR PADRÃO
    // -------------------------------
    public Motorista() { }

    // -------------------------------
    // GETTERS E SETTERS
    // -------------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getHorasDirigidas() {
        return horasDirigidas;
    }

    public void setHorasDirigidas(Integer horasDirigidas) {
        this.horasDirigidas = horasDirigidas;
    }

    public Integer getKmDesdeTroca() {
        return kmDesdeTroca;
    }

    public void setKmDesdeTroca(Integer kmDesdeTroca) {
        this.kmDesdeTroca = kmDesdeTroca;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }

    public void setDisponivel(Boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Integer getHorasDescanso() {
        return horasDescanso;
    }

    public void setHorasDescanso(Integer horasDescanso) {
        this.horasDescanso = horasDescanso;
    }
}

