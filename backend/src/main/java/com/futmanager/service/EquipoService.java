package com.futmanager.service;

import com.futmanager.dto.EquipoDTO;
import com.futmanager.entity.Equipo;
import com.futmanager.mapper.EquipoMapper;
import com.futmanager.repository.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final EquipoMapper equipoMapper;

    public EquipoService(EquipoRepository equipoRepository, EquipoMapper equipoMapper) {
        this.equipoRepository = equipoRepository;
        this.equipoMapper = equipoMapper;
    }

    public List<EquipoDTO> findAll() {
        return equipoRepository.findAll().stream()
                .map(equipoMapper::toDTO)
                .collect(Collectors.toList());
    }

    public EquipoDTO findById(Long id) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + id));
        return equipoMapper.toDTO(equipo);
    }

    public EquipoDTO create(EquipoDTO dto) {
        Equipo equipo = equipoMapper.toEntity(dto);
        return equipoMapper.toDTO(equipoRepository.save(equipo));
    }

    public EquipoDTO update(Long id, EquipoDTO dto) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado con id: " + id));
        equipo.setNombre(dto.getNombre());
        equipo.setLiga(dto.getLiga());
        return equipoMapper.toDTO(equipoRepository.save(equipo));
    }

    public void delete(Long id) {
        if (!equipoRepository.existsById(id)) {
            throw new RuntimeException("Equipo no encontrado con id: " + id);
        }
        equipoRepository.deleteById(id);
    }
}
