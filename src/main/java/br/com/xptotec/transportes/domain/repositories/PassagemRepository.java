package br.com.xptotec.transportes.domain.repositories;

import br.com.xptotec.transportes.domain.entities.Passagem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassagemRepository extends JpaRepository<Passagem, Long> {}
