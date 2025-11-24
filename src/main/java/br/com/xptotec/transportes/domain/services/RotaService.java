package br.com.xptotec.transportes.domain.services;

import br.com.xptotec.transportes.domain.entities.Rota;
import br.com.xptotec.transportes.domain.repositories.RotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RotaService {

    private final RotaRepository repository;

    public RotaService(RotaRepository repository) {
        this.repository = repository;
    }

    public List<Rota> listar() {
        return repository.findAll();
    }

    public Rota buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Rota salvar(Rota r) {
        validar(r);
        return repository.save(r);
    }

    public Rota atualizar(Long id, Rota nova) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setOrigem(nova.getOrigem());
                    existente.setDestino(nova.getDestino());
                    existente.setDistanciaTotal(nova.getDistanciaTotal());
                    return repository.save(existente);
                })
                .orElse(null);
    }

    public boolean deletar(Long id) {
        return repository.findById(id)
                .map(r -> {
                    repository.delete(r);
                    return true;
                })
                .orElse(false);
    }

    // --------------------------
    // REGRAS DE NEGÓCIO
    // --------------------------
    private void validar(Rota r) {
        if (r.getDistanciaTotal() != null && r.getDistanciaTotal() < 0) {
            throw new IllegalArgumentException("Distância total não pode ser negativa.");
        }

        if (r.getOrigem() == null || r.getOrigem().isBlank()) {
            throw new IllegalArgumentException("Origem não pode ser vazia.");
        }

        if (r.getDestino() == null || r.getDestino().isBlank()) {
            throw new IllegalArgumentException("Destino não pode ser vazio.");
        }
    }
}
