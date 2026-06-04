package com.futmanager.mapper;

import com.futmanager.dto.JugadorDTO;
import com.futmanager.entity.Jugador;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JugadorMapper {

    @Mapping(source = "equipo.id", target = "equipoId")
    @Mapping(source = "equipo.nombre", target = "equipoNombre")
    JugadorDTO toDTO(Jugador jugador);

    @Mapping(source = "equipoId", target = "equipo.id")
    Jugador toEntity(JugadorDTO dto);
}
