package com.futmanager.service;

import com.futmanager.dto.CartaFutDTO;
import com.futmanager.entity.CartaFut;
import com.futmanager.entity.Jugador;
import com.futmanager.mapper.CartaFutMapper;
import com.futmanager.repository.CartaFutRepository;
import com.futmanager.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartaFutService {

    private final CartaFutRepository cartaFutRepository;
    private final JugadorRepository jugadorRepository;
    private final CartaFutMapper cartaFutMapper;

    public CartaFutService(CartaFutRepository cartaFutRepository, JugadorRepository jugadorRepository,
            CartaFutMapper cartaFutMapper) {
        this.cartaFutRepository = cartaFutRepository;
        this.jugadorRepository = jugadorRepository;
        this.cartaFutMapper = cartaFutMapper;
    }

    public List<CartaFutDTO> findAll() {
        return cartaFutRepository.findAll().stream()
                .map(cartaFutMapper::toDTO)
                .collect(Collectors.toList());
    }

    public CartaFutDTO findById(Long id) {
        CartaFut carta = cartaFutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carta no encontrada con id: " + id));
        return cartaFutMapper.toDTO(carta);
    }

    public CartaFutDTO create(CartaFutDTO dto) {
        Jugador jugador = jugadorRepository.findById(dto.getJugadorId())
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + dto.getJugadorId()));
        CartaFut carta = cartaFutMapper.toEntity(dto);
        carta.setJugador(jugador);
        return cartaFutMapper.toDTO(cartaFutRepository.save(carta));
    }

    public CartaFutDTO update(Long id, CartaFutDTO dto) {
        CartaFut carta = cartaFutRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carta no encontrada con id: " + id));
        Jugador jugador = jugadorRepository.findById(dto.getJugadorId())
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + dto.getJugadorId()));
        carta.setJugador(jugador);
        carta.setVersion(dto.getVersion());
        carta.setRating(dto.getRating());
        carta.setPac(dto.getPac());
        carta.setSho(dto.getSho());
        carta.setPas(dto.getPas());
        carta.setDri(dto.getDri());
        carta.setDef(dto.getDef());
        carta.setPhy(dto.getPhy());
        return cartaFutMapper.toDTO(cartaFutRepository.save(carta));
    }

    public void delete(Long id) {
        if (!cartaFutRepository.existsById(id)) {
            throw new RuntimeException("Carta no encontrada con id: " + id);
        }
        cartaFutRepository.deleteById(id);
    }
}
