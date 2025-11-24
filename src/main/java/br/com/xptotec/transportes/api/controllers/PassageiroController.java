package br.com.xptotec.transportes.api.controllers;

import br.com.xptotec.transportes.domain.entities.Passageiro;
import br.com.xptotec.transportes.domain.repositories.PassageiroRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passageiros")
public class PassageiroController {

    private final PassageiroRepository repository;

    public PassageiroController(PassageiroRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Passageiro> listarTudo() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passageiro> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Passageiro criar(@RequestBody Passageiro passageiro) {
        return repository.save(passageiro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Passageiro> atualizar(@PathVariable Long id, @RequestBody Passageiro novo) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setNome(novo.getNome());
                    existente.setDocumento(novo.getDocumento());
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
