package br.com.xptotec.transportes.api.controllers;

import br.com.xptotec.transportes.domain.entities.Rota;
import br.com.xptotec.transportes.domain.repositories.RotaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rotas")
public class RotaController {

    private final RotaRepository repository;

    public RotaController(RotaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Rota> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rota> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Rota criar(@RequestBody Rota rota) {
        return repository.save(rota);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rota> atualizar(@PathVariable Long id, @RequestBody Rota nova) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setOrigem(nova.getOrigem());
                    existente.setDestino(nova.getDestino());
                    existente.setDistanciaTotal(nova.getDistanciaTotal());
                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        return repository.findById(id)
                .map(r -> {
                    repository.delete(r);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

