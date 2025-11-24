
package br.com.xptotec.transportes.api.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.xptotec.transportes.domain.entities.Motorista;
import br.com.xptotec.transportes.domain.services.MotoristaService;

import java.util.List;

@RestController
@RequestMapping("/motoristas")
public class MotoristaController {

    private final MotoristaService service;

    public MotoristaController(MotoristaService s){
        this.service = s;
    }

    // ➤ CADASTRAR MOTORISTA
    @PostMapping
    public ResponseEntity<Motorista> criar(@RequestBody Motorista m) {
        Motorista salvo = service.salvar(m);
        return ResponseEntity.ok(salvo);
    }

    // ➤ LISTAR MOTORISTAS
    @GetMapping
    public List<Motorista> listar() {
        return service.listar();
    }

    // REMOVER MOTORISTA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        boolean removido = service.deletar(id);

    if (!removido) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.noContent().build();
}
    @PutMapping("/{id}")
    public ResponseEntity<Motorista> atualizar(
        @PathVariable Long id,
        @RequestBody Motorista dados) {

    Motorista atualizado = service.atualizar(id, dados);

    if (atualizado == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(atualizado);
}


    // ➤ BUSCAR MOTORISTA POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Motorista> buscar(@PathVariable Long id) {
        Motorista motorista = service.buscarPorId(id);
        if (motorista == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(motorista);
    }

    // ➤ SEUS ENDPOINTS EXISTENTES:
    @PostMapping("/pode-continuar")
    public boolean podeContinuar(@RequestBody Motorista m){
        return service.podeContinuar(m);
    }

    @PostMapping("/pode-assumir")
    public boolean podeAssumir(@RequestBody Motorista m){
        return service.podeAssumir(m);
    }
}

