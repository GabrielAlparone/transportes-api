package br.com.xptotec.transportes.domain.services;

import br.com.xptotec.transportes.domain.entities.Motorista;
import br.com.xptotec.transportes.domain.entities.Viagem;
import br.com.xptotec.transportes.domain.repositories.ViagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ViagemService {

    private final ViagemRepository repository;
    private final MotoristaService motoristaService;

    public ViagemService(ViagemRepository repository, MotoristaService motoristaService) {
        this.repository = repository;
        this.motoristaService = motoristaService;
    }

    public List<Viagem> listar() {
        return repository.findAll();
    }

    public Viagem buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Viagem salvar(Viagem v) {

        if (!motoristaService.podeAssumir(v.getMotoristaAtual())) {
            throw new RuntimeException("Motorista precisa descansar 12h");
        }

        return repository.save(v);
    }

    public Viagem atualizar(Long id, Viagem nova) {
        return repository.findById(id)
                .map(existente -> {

                    Motorista m = nova.getMotoristaAtual();

                    if (!motoristaService.podeContinuar(m)) {
                        throw new RuntimeException("Motorista excedeu limite de horas");
                    }

                    existente.setMotoristaAtual(m);
                    existente.setRota(nova.getRota());
                    existente.setOnibus(nova.getOnibus());
                    existente.setHorarioPartida(nova.getHorarioPartida());

                    return repository.save(existente);
                })
                .orElse(null);
    }

    public boolean deletar(Long id) {
        return repository.findById(id).map(v -> {
            repository.delete(v);
            return true;
        }).orElse(false);
    }
}
