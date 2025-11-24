package br.com.xptotec.transportes.domain.repositories;

import br.com.xptotec.transportes.domain.entities.Assento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssentoRepository extends JpaRepository<Assento, Long> {}
