package br.com.xptotec.transportes.api.controllers;

import br.com.xptotec.transportes.domain.entities.Parada;
import br.com.xptotec.transportes.domain.repositories.ParadaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paradas")
public class ParadaController {

    private final ParadaRepository repository;

    public ParadaController(ParadaRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Parada> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Parada> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Parada criar(@RequestBody Parada parada) {
        return repository.save(parada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Parada> atualizar(@PathVariable Long id, @RequestBody Parada nova) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNome(nova.getNome());
                    existente.setKmDaOrigem(nova.getKmDaOrigem());
                    existente.setRota(nova.getRota());
                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        return repository.findById(id)
                .map(p -> {
                    repository.delete(p);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
