package com.futmanager.mapper;

import com.futmanager.dto.EquipoDTO;
import com.futmanager.entity.Equipo;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EquipoMapper {
    EquipoDTO toDTO(Equipo equipo);

    Equipo toEntity(EquipoDTO dto);
}
