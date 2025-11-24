package br.com.xptotec.transportes.domain.repositories;

import br.com.xptotec.transportes.domain.entities.Passageiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassageiroRepository extends JpaRepository<Passageiro, Long> {}
