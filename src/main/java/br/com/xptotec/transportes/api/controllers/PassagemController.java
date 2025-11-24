package br.com.xptotec.transportes.api.controllers;

import br.com.xptotec.transportes.domain.entities.Passagem;
import br.com.xptotec.transportes.domain.entities.Viagem;
import br.com.xptotec.transportes.domain.entities.Onibus;
import br.com.xptotec.transportes.domain.enums.TipoPagamento;
import br.com.xptotec.transportes.domain.repositories.PassagemRepository;
import br.com.xptotec.transportes.domain.services.PrecoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/passagens")
public class PassagemController {

    private final PassagemRepository repository;
    private final PrecoService precoService;

    public PassagemController(PassagemRepository repository, PrecoService precoService) {
        this.repository = repository;
        this.precoService = precoService;
    }

    @GetMapping
    public List<Passagem> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passagem> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Passagem criar(@RequestBody Passagem p) {

        // Viagem da passagem
        Viagem v = p.getViagem();

        // Verifica se o passageiro está indo até o final da rota
        boolean percursoCompleto =
                p.getTrechoOrigemKm() == 0 &&
                p.getTrechoDestinoKm().equals(v.getRota().getDistanciaTotal());

        // Ônibus vem da viagem
        Onibus onibus = v.getOnibus();

        double precoBase = precoService.calcularPrecoBase(onibus);
        double precoFinal = precoService.aplicarDescontos(precoBase, percursoCompleto, 10);

        p.setPreco(precoFinal);

        // Define forma de pagamento automática
        p.setTipoPagamento(p.getViaInternet()
                ? TipoPagamento.CARTAO
                : TipoPagamento.DINHEIRO);

        return repository.save(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody Passagem nova) {
        return repository.findById(id)
                .map(existente -> {

                    existente.setPassageiro(nova.getPassageiro());
                    existente.setViagem(nova.getViagem());
                    existente.setTrechoOrigemKm(nova.getTrechoOrigemKm());
                    existente.setTrechoDestinoKm(nova.getTrechoDestinoKm());
                    existente.setTipoPagamento(nova.getTipoPagamento());
                    existente.setViaInternet(nova.getViaInternet());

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

