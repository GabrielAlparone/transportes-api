package br.com.xptotec.transportes.api.controllers;

import br.com.xptotec.transportes.domain.entities.Assento;
import br.com.xptotec.transportes.domain.repositories.AssentoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assentos")
public class AssentoController {

    private final AssentoRepository repository;

    public AssentoController(AssentoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Assento> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assento> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Assento criar(@RequestBody Assento a) {
        return repository.save(a);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Assento novo) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNumero(novo.getNumero());
                    existente.setViagem(novo.getViagem());
                    existente.setPassageiro(novo.getPassageiro());
                    return ResponseEntity.ok(repository.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        return repository.findById(id)
                .map(e -> {
                    repository.delete(e);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

