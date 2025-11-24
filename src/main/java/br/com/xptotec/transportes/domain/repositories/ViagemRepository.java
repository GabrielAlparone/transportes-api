package br.com.xptotec.transportes.domain.repositories;

import br.com.xptotec.transportes.domain.entities.Viagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ViagemRepository extends JpaRepository<Viagem, Long> {}
