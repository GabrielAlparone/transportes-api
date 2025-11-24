package br.com.xptotec.transportes.domain.repositories;

import br.com.xptotec.transportes.domain.entities.Parada;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParadaRepository extends JpaRepository<Parada, Long> {}
