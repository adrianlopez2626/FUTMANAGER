package com.futmanager.repository;

import com.futmanager.entity.CartaFut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartaFutRepository extends JpaRepository<CartaFut, Long> {
    Optional<CartaFut> findByJugadorId(Long jugadorId);
}
