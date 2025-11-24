package br.com.xptotec.transportes.domain.services;

import br.com.xptotec.transportes.domain.entities.Motorista;
import br.com.xptotec.transportes.domain.repositories.MotoristaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MotoristaService {

    private final MotoristaRepository repo;

    public MotoristaService(MotoristaRepository r){
        this.repo = r;
    }

    // ➤ SALVAR MOTORISTA
    public Motorista salvar(Motorista m){
        return repo.save(m);
    }

    // ➤ LISTAR TODOS
    public List<Motorista> listar() {
        return repo.findAll();
    }

    public boolean deletar(Long id) {
    return repo.findById(id)
            .map(m -> {
                repo.delete(m);
                return true;
            })
            .orElse(false);
}


    // ➤ BUSCAR POR ID
    public Motorista buscarPorId(Long id){
        return repo.findById(id).orElse(null);
    }

    // ➤ LÓGICAS EXISTENTES
    public boolean podeContinuar(Motorista m){ 
        if (m == null) return false;

        boolean excedeuHoras = m.getHorasDirigidas() >= 6;
        boolean excedeuKm = m.getKmDesdeTroca() >= 400;

        return !(excedeuHoras || excedeuKm);
    }

    public boolean podeAssumir(Motorista m){
        if (m == null) return false;

        boolean descansoSuficiente = m.getHorasDescanso() >= 12;
        boolean disponivel = Boolean.TRUE.equals(m.getDisponivel());

        return descansoSuficiente && disponivel;
    }

    public Motorista atualizar(Long id, Motorista novos) {
    return repo.findById(id)
        .map(existente -> {

            existente.setNome(novos.getNome());
            existente.setHorasDirigidas(novos.getHorasDirigidas());
            existente.setKmDesdeTroca(novos.getKmDesdeTroca());
            existente.setDisponivel(novos.getDisponivel());
            existente.setHorasDescanso(novos.getHorasDescanso());

            return repo.save(existente);
        })
        .orElse(null);
}

}
