package com.futmanager.service;

import com.futmanager.dto.JugadorDTO;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import com.futmanager.mapper.JugadorMapper;
import com.futmanager.repository.EquipoRepository;
import com.futmanager.repository.JugadorRepository;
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
class JugadorServiceTest {

    @Mock
    private JugadorRepository jugadorRepository;

    @Mock
    private EquipoRepository equipoRepository;

    @Mock
    private JugadorMapper jugadorMapper;

    @InjectMocks
    private JugadorService jugadorService;

    private Equipo equipo;
    private Jugador jugador;

    @BeforeEach
    void setUp() {
        equipo = new Equipo("Real Madrid CF", "La Liga");
        equipo.setId(1L);
        jugador = new Jugador("Vinícius Jr.", "EI", "Brasil", equipo);
        jugador.setId(1L);
    }

    @Test
    void findAll_shouldReturnAllJugadores() {
        Jugador jugador2 = new Jugador("Bellingham", "MC", "Inglaterra", equipo);
        jugador2.setId(2L);
        when(jugadorRepository.findAll()).thenReturn(Arrays.asList(jugador, jugador2));

        JugadorDTO dto1 = new JugadorDTO();
        dto1.setNombre("Vinícius Jr.");
        JugadorDTO dto2 = new JugadorDTO();
        dto2.setNombre("Bellingham");
        when(jugadorMapper.toDTO(jugador)).thenReturn(dto1);
        when(jugadorMapper.toDTO(jugador2)).thenReturn(dto2);

        List<JugadorDTO> result = jugadorService.findAll();

        assertEquals(2, result.size());
        assertEquals("Vinícius Jr.", result.get(0).getNombre());
    }

    @Test
    void findById_shouldReturnJugador() {
        when(jugadorRepository.findById(1L)).thenReturn(Optional.of(jugador));

        JugadorDTO dto = new JugadorDTO();
        dto.setNombre("Vinícius Jr.");
        dto.setPosicion("EI");
        dto.setNacionalidad("Brasil");
        when(jugadorMapper.toDTO(jugador)).thenReturn(dto);

        JugadorDTO result = jugadorService.findById(1L);

        assertEquals("Vinícius Jr.", result.getNombre());
        assertEquals("EI", result.getPosicion());
        assertEquals("Brasil", result.getNacionalidad());
    }

    @Test
    void findById_notFound_shouldThrow() {
        when(jugadorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> jugadorService.findById(99L));
    }

    @Test
    void create_shouldSaveJugador() {
        when(equipoRepository.findById(1L)).thenReturn(Optional.of(equipo));
        when(jugadorRepository.save(any(Jugador.class))).thenReturn(jugador);

        JugadorDTO dto = new JugadorDTO();
        dto.setNombre("Vinícius Jr.");
        dto.setPosicion("EI");
        dto.setNacionalidad("Brasil");
        dto.setEquipoId(1L);

        when(jugadorMapper.toEntity(dto)).thenReturn(jugador);
        when(jugadorMapper.toDTO(jugador)).thenReturn(dto);

        JugadorDTO result = jugadorService.create(dto);

        assertNotNull(result);
        assertEquals("Vinícius Jr.", result.getNombre());
        verify(jugadorRepository).save(any(Jugador.class));
    }

    @Test
    void create_equipoNotFound_shouldThrow() {
        when(equipoRepository.findById(99L)).thenReturn(Optional.empty());

        JugadorDTO dto = new JugadorDTO();
        dto.setEquipoId(99L);

        assertThrows(RuntimeException.class, () -> jugadorService.create(dto));
    }

    @Test
    void delete_shouldDeleteJugador() {
        when(jugadorRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> jugadorService.delete(1L));
        verify(jugadorRepository).deleteById(1L);
    }

    @Test
    void delete_notFound_shouldThrow() {
        when(jugadorRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> jugadorService.delete(99L));
    }
}
