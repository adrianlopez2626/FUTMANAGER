package com.futmanager.mapper;

import com.futmanager.dto.CartaFutDTO;
import com.futmanager.entity.CartaFut;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartaFutMapper {

    @Mapping(source = "jugador.id", target = "jugadorId")
    @Mapping(source = "jugador.nombre", target = "jugadorNombre")
    @Mapping(source = "jugador.posicion", target = "posicion")
    @Mapping(source = "jugador.nacionalidad", target = "nacionalidad")
    @Mapping(source = "jugador.equipo.nombre", target = "equipoNombre")
    CartaFutDTO toDTO(CartaFut carta);

    @Mapping(source = "jugadorId", target = "jugador.id")
    CartaFut toEntity(CartaFutDTO dto);
}
