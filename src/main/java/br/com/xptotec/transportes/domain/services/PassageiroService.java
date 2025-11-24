package br.com.xptotec.transportes.domain.services;

import br.com.xptotec.transportes.domain.entities.Passageiro;
import br.com.xptotec.transportes.domain.repositories.PassageiroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassageiroService {

    private final PassageiroRepository repository;

    public PassageiroService(PassageiroRepository repository) {
        this.repository = repository;
    }

    public List<Passageiro> listar() {
        return repository.findAll();
    }

    public Passageiro buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Passageiro salvar(Passageiro p) {
        return repository.save(p);
    }

    public Passageiro atualizar(Long id, Passageiro novo) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNome(novo.getNome());
                    existente.setDocumento(novo.getDocumento());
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
