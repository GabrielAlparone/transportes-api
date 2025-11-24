package br.com.xptotec.transportes.domain.services;

import br.com.xptotec.transportes.domain.entities.Parada;
import br.com.xptotec.transportes.domain.repositories.ParadaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParadaService {

    private final ParadaRepository repository;

    public ParadaService(ParadaRepository repository) {
        this.repository = repository;
    }

    public List<Parada> listar() {
        return repository.findAll();
    }

    public Parada buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Parada salvar(Parada p) {
        return repository.save(p);
    }

    public Parada atualizar(Long id, Parada novo) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNome(novo.getNome());
                    existente.setKmDaOrigem(novo.getKmDaOrigem());
                    existente.setRota(novo.getRota());
                    return repository.save(existente);
                })
                .orElse(null);
    }

    public boolean deletar(Long id) {
        return repository.findById(id).map(p -> {
            repository.delete(p);
            return true;
        }).orElse(false);
    }
}
