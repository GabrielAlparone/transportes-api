package br.com.xptotec.transportes.domain.services;

import br.com.xptotec.transportes.domain.entities.Passagem;
import br.com.xptotec.transportes.domain.entities.Onibus;
import br.com.xptotec.transportes.domain.entities.Viagem;
import br.com.xptotec.transportes.domain.repositories.PassagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PassagemService {

    private final PassagemRepository repository;
    private final PrecoService precoService;

    public PassagemService(PassagemRepository repository, PrecoService precoService) {
        this.repository = repository;
        this.precoService = precoService;
    }

    public List<Passagem> listar() {
        return repository.findAll();
    }

    public Passagem buscar(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Passagem salvar(Passagem p) {


        Viagem v = p.getViagem();

        boolean percursoCompleto =
                p.getTrechoOrigemKm() == 0 &&
                p.getTrechoDestinoKm().equals(v.getRota().getDistanciaTotal());


        Onibus o = v.getOnibus();

        double precoBase = precoService.calcularPrecoBase(o);
        double precoFinal = precoService.aplicarDescontos(precoBase, percursoCompleto, 10);

        p.setPreco(precoFinal);

        return repository.save(p);
    }

    public Passagem atualizar(Long id, Passagem novo) {
        return repository.findById(id)
                .map(existente -> {

                    existente.setPassageiro(novo.getPassageiro());
                    existente.setViagem(novo.getViagem());
                    existente.setTrechoOrigemKm(novo.getTrechoOrigemKm());
                    existente.setTrechoDestinoKm(novo.getTrechoDestinoKm());
                    existente.setViaInternet(novo.getViaInternet());
                    existente.setTipoPagamento(novo.getTipoPagamento());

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

