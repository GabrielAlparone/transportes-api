package br.com.xptotec.transportes.api.controllers;

import br.com.xptotec.transportes.domain.entities.Viagem;
import br.com.xptotec.transportes.domain.entities.Motorista;
import br.com.xptotec.transportes.domain.entities.Onibus;
import br.com.xptotec.transportes.domain.repositories.ViagemRepository;
import br.com.xptotec.transportes.domain.repositories.MotoristaRepository;
import br.com.xptotec.transportes.domain.repositories.OnibusRepository;
import br.com.xptotec.transportes.domain.services.MotoristaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/viagens")
public class ViagemController {

    private final ViagemRepository repository;
    private final MotoristaRepository motoristaRepo;
    private final OnibusRepository onibusRepo;
    private final MotoristaService motoristaService;

    public ViagemController(ViagemRepository repository,
                            MotoristaRepository motoristaRepo,
                            OnibusRepository onibusRepo,
                            MotoristaService motoristaService) {
        this.repository = repository;
        this.motoristaRepo = motoristaRepo;
        this.onibusRepo = onibusRepo;
        this.motoristaService = motoristaService;
    }

    @GetMapping
    public List<Viagem> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Viagem> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody Viagem v) {

        // validar motorista
        Motorista m = v.getMotoristaAtual();
        if (!motoristaService.podeAssumir(m)) {
            return ResponseEntity.badRequest().body("Motorista precisa descansar 12h");
        }

        // validar onibus
        Onibus o = v.getOnibus();
        if (o == null) {
            return ResponseEntity.badRequest().body("Ônibus não informado");
        }

        return ResponseEntity.ok(repository.save(v));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Viagem nova) {

        return repository.findById(id)
                .map(existente -> {

                    // se motorisa não puder continuar → troca motorista
                    Motorista m = nova.getMotoristaAtual();
                    if (!motoristaService.podeContinuar(m)) {
                        return ResponseEntity.badRequest().body("Motorista excedeu limite de horas");
                    }

                    existente.setMotoristaAtual(m);
                    existente.setHorarioPartida(nova.getHorarioPartida());
                    existente.setRota(nova.getRota());
                    existente.setOnibus(nova.getOnibus());

                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        return repository.findById(id)
                .map(v -> {
                    repository.delete(v);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
