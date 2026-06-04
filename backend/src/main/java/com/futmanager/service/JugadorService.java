package com.futmanager.service;

import com.futmanager.dto.JugadorDTO;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import com.futmanager.mapper.JugadorMapper;
import com.futmanager.repository.EquipoRepository;
import com.futmanager.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;
    private final EquipoRepository equipoRepository;
    private final JugadorMapper jugadorMapper;

    public JugadorService(JugadorRepository jugadorRepository, EquipoRepository equipoRepository,
            JugadorMapper jugadorMapper) {
        this.jugadorRepository = jugadorRepository;
        this.equipoRepository = equipoRepository;
        this.jugadorMapper = jugadorMapper;
    }

    public List<JugadorDTO> findAll() {
        return jugadorRepository.findAll().stream()
                .map(jugadorMapper::toDTO)
                .collect(Collectors.toList());
    }

    public JugadorDTO findById(Long id) {
        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + id));
        return jugadorMapper.toDTO(jugador);
    }

    public JugadorDTO create(JugadorDTO dto) {
        Equipo equipo = equipoRepository.findById(dto.getEquipoId())
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + dto.getEquipoId()));
        Jugador jugador = jugadorMapper.toEntity(dto);
        jugador.setEquipo(equipo); // MapStruct mappings won't fetch from DB, we set the associated object
                                   // explicitly
        return jugadorMapper.toDTO(jugadorRepository.save(jugador));
    }

    public JugadorDTO update(Long id, JugadorDTO dto) {
        Jugador jugador = jugadorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado con id: " + id));
        Equipo equipo = equipoRepository.findById(dto.getEquipoId())
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + dto.getEquipoId()));
        jugador.setNombre(dto.getNombre());
        jugador.setPosicion(dto.getPosicion());
        jugador.setNacionalidad(dto.getNacionalidad());
        jugador.setEquipo(equipo);
        return jugadorMapper.toDTO(jugadorRepository.save(jugador));
    }

    public void delete(Long id) {
        if (!jugadorRepository.existsById(id)) {
            throw new RuntimeException("Jugador no encontrado con id: " + id);
        }
        jugadorRepository.deleteById(id);
    }
}
