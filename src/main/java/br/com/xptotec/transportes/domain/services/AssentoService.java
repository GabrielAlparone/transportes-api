package br.com.xptotec.transportes.domain.services;

import br.com.xptotec.transportes.domain.entities.Assento;
import br.com.xptotec.transportes.domain.repositories.AssentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssentoService {

    private final AssentoRepository repository;

    public AssentoService(AssentoRepository repository) {
        this.repository = repository;
    }

    public List<Assento> listar() {
        return repository.findAll();
    }

    public Assento buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Assento salvar(Assento a) {
        return repository.save(a);
    }

    public Assento atualizar(Long id, Assento novo) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNumero(novo.getNumero());
                    existente.setViagem(novo.getViagem());
                    existente.setPassageiro(novo.getPassageiro());
                    return repository.save(existente);
                })
                .orElse(null);
    }

    public boolean deletar(Long id) {
        return repository.findById(id).map(a -> {
            repository.delete(a);
            return true;
        }).orElse(false);
    }
}
