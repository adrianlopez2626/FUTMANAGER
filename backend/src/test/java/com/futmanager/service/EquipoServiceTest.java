package com.futmanager.service;

import com.futmanager.dto.EquipoDTO;
import com.futmanager.entity.Equipo;
import com.futmanager.repository.EquipoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipoServiceTest {

    @Mock
    private EquipoRepository equipoRepository;

    @InjectMocks
    private EquipoService equipoService;

    private Equipo equipo;

    @BeforeEach
    void setUp() {
        equipo = new Equipo("Real Madrid CF", "La Liga");
        equipo.setId(1L);
    }

    @Test
    void findAll_shouldReturnAllEquipos() {
        Equipo equipo2 = new Equipo("FC Barcelona", "La Liga");
        equipo2.setId(2L);
        when(equipoRepository.findAll()).thenReturn(Arrays.asList(equipo, equipo2));

        List<EquipoDTO> result = equipoService.findAll();

        assertEquals(2, result.size());
        assertEquals("Real Madrid CF", result.get(0).getNombre());
        assertEquals("FC Barcelona", result.get(1).getNombre());
        verify(equipoRepository).findAll();
    }

    @Test
    void findById_shouldReturnEquipo() {
        when(equipoRepository.findById(1L)).thenReturn(Optional.of(equipo));

        EquipoDTO result = equipoService.findById(1L);

        assertEquals("Real Madrid CF", result.getNombre());
        assertEquals("La Liga", result.getLiga());
    }

    @Test
    void findById_notFound_shouldThrowException() {
        when(equipoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> equipoService.findById(99L));
    }

    @Test
    void create_shouldSaveAndReturnEquipo() {
        when(equipoRepository.save(any(Equipo.class))).thenReturn(equipo);

        EquipoDTO dto = new EquipoDTO(null, "Real Madrid CF", "La Liga");
        EquipoDTO result = equipoService.create(dto);

        assertNotNull(result);
        assertEquals("Real Madrid CF", result.getNombre());
        verify(equipoRepository).save(any(Equipo.class));
    }

    @Test
    void update_shouldUpdateAndReturnEquipo() {
        when(equipoRepository.findById(1L)).thenReturn(Optional.of(equipo));
        when(equipoRepository.save(any(Equipo.class))).thenReturn(equipo);

        EquipoDTO dto = new EquipoDTO(null, "Real Madrid Updated", "La Liga");
        EquipoDTO result = equipoService.update(1L, dto);

        assertNotNull(result);
        verify(equipoRepository).save(any(Equipo.class));
    }

    @Test
    void delete_shouldDeleteEquipo() {
        when(equipoRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> equipoService.delete(1L));
        verify(equipoRepository).deleteById(1L);
    }

    @Test
    void delete_notFound_shouldThrowException() {
        when(equipoRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> equipoService.delete(99L));
    }
}
