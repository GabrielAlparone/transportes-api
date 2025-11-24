package br.com.xptotec.transportes.api.controllers;

import br.com.xptotec.transportes.domain.entities.Onibus;
import br.com.xptotec.transportes.domain.repositories.OnibusRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/onibus")
public class OnibusController {

    private final OnibusRepository repository;

    public OnibusController(OnibusRepository repository) {
        this.repository = repository;
    }

    // LISTAR TODOS
    @GetMapping
    public List<Onibus> listar() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Onibus> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // INSERIR (CRIAR)
    @PostMapping
    public ResponseEntity<Onibus> criar(@RequestBody Onibus onibus) {
        Onibus salvo = repository.save(onibus);
        return ResponseEntity.ok(salvo);
    }

    // ATUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<Onibus> atualizar(
            @PathVariable Long id,
            @RequestBody Onibus dados) {

        Optional<Onibus> existente = repository.findById(id);

        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Onibus onibus = existente.get();

        onibus.setPlaca(dados.getPlaca());
        onibus.setTipo(dados.getTipo());
        onibus.setCapacidade(dados.getCapacidade());
        onibus.setKmAtual(dados.getKmAtual());
        onibus.setKmUltimaRevisao(dados.getKmUltimaRevisao());

        Onibus atualizado = repository.save(onibus);

        return ResponseEntity.ok(atualizado);
    }

    // REMOVER
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // MÉTODO EXISTENTE
    @GetMapping("/revisao")
    public String revisao() {
        return "Onibus em revisão";
    }
}
