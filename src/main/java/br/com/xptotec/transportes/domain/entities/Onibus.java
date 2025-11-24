package br.com.xptotec.transportes.domain.entities;

import jakarta.persistence.*;
import br.com.xptotec.transportes.domain.enums.TipoOnibus;

@Entity
public class Onibus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;

    @Enumerated(EnumType.STRING)
    private TipoOnibus tipo;

    private Integer capacidade;

    private Integer kmAtual;

    private Integer kmUltimaRevisao;

    // ----------------------------
    // CONSTRUTOR PADRÃO
    // ----------------------------
    public Onibus() { }

    // ----------------------------
    // GETTERS e SETTERS
    // ----------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public TipoOnibus getTipo() {
        return tipo;
    }

    public void setTipo(TipoOnibus tipo) {
        this.tipo = tipo;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public Integer getKmAtual() {
        return kmAtual;
    }

    public void setKmAtual(Integer kmAtual) {
        this.kmAtual = kmAtual;
    }

    public Integer getKmUltimaRevisao() {
        return kmUltimaRevisao;
    }

    public void setKmUltimaRevisao(Integer kmUltimaRevisao) {
        this.kmUltimaRevisao = kmUltimaRevisao;
    }
}

