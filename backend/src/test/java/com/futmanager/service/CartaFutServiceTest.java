package com.futmanager.service;

import com.futmanager.dto.CartaFutDTO;
import com.futmanager.entity.CartaFut;
import com.futmanager.entity.Equipo;
import com.futmanager.entity.Jugador;
import com.futmanager.mapper.CartaFutMapper;
import com.futmanager.repository.CartaFutRepository;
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
class CartaFutServiceTest {

    @Mock
    private CartaFutRepository cartaFutRepository;

    @Mock
    private JugadorRepository jugadorRepository;

    @Mock
    private CartaFutMapper cartaFutMapper;

    @InjectMocks
    private CartaFutService cartaFutService;

    private Equipo equipo;
    private Jugador jugador;
    private CartaFut carta;

    @BeforeEach
    void setUp() {
        equipo = new Equipo("Real Madrid CF", "La Liga");
        equipo.setId(1L);
        jugador = new Jugador("Vinícius Jr.", "EI", "Brasil", equipo);
        jugador.setId(1L);
        carta = new CartaFut(jugador, "TOTY", 97, 99, 93, 89, 96, 35, 68);
        carta.setId(1L);
    }

    @Test
    void findAll_shouldReturnAllCartas() {
        when(cartaFutRepository.findAll()).thenReturn(Arrays.asList(carta));

        CartaFutDTO mappedDto = new CartaFutDTO();
        mappedDto.setJugadorNombre("Vinícius Jr.");
        mappedDto.setVersion("TOTY");
        mappedDto.setRating(97);
        when(cartaFutMapper.toDTO(carta)).thenReturn(mappedDto);

        List<CartaFutDTO> result = cartaFutService.findAll();

        assertEquals(1, result.size());
        assertEquals("Vinícius Jr.", result.get(0).getJugadorNombre());
        assertEquals("TOTY", result.get(0).getVersion());
        assertEquals(97, result.get(0).getRating());
    }

    @Test
    void findById_shouldReturnCarta() {
        when(cartaFutRepository.findById(1L)).thenReturn(Optional.of(carta));

        CartaFutDTO mappedDto = new CartaFutDTO();
        mappedDto.setRating(97);
        mappedDto.setPac(99);
        mappedDto.setSho(93);
        when(cartaFutMapper.toDTO(carta)).thenReturn(mappedDto);

        CartaFutDTO result = cartaFutService.findById(1L);

        assertEquals(97, result.getRating());
        assertEquals(99, result.getPac());
        assertEquals(93, result.getSho());
    }

    @Test
    void findById_notFound_shouldThrow() {
        when(cartaFutRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> cartaFutService.findById(99L));
    }

    @Test
    void create_shouldSaveCarta() {
        when(jugadorRepository.findById(1L)).thenReturn(Optional.of(jugador));
        when(cartaFutRepository.save(any(CartaFut.class))).thenReturn(carta);

        CartaFutDTO dto = new CartaFutDTO();
        dto.setJugadorId(1L);
        dto.setVersion("TOTY");
        dto.setRating(97);
        dto.setPac(99);
        dto.setSho(93);
        dto.setPas(89);
        dto.setDri(96);
        dto.setDef(35);
        dto.setPhy(68);

        when(cartaFutMapper.toEntity(dto)).thenReturn(carta);
        when(cartaFutMapper.toDTO(carta)).thenReturn(dto);

        CartaFutDTO result = cartaFutService.create(dto);

        assertNotNull(result);
        assertEquals("TOTY", result.getVersion());
        verify(cartaFutRepository).save(any(CartaFut.class));
    }

    @Test
    void create_jugadorNotFound_shouldThrow() {
        when(jugadorRepository.findById(99L)).thenReturn(Optional.empty());

        CartaFutDTO dto = new CartaFutDTO();
        dto.setJugadorId(99L);

        assertThrows(RuntimeException.class, () -> cartaFutService.create(dto));
    }

    @Test
    void delete_shouldDeleteCarta() {
        when(cartaFutRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> cartaFutService.delete(1L));
        verify(cartaFutRepository).deleteById(1L);
    }

    @Test
    void delete_notFound_shouldThrow() {
        when(cartaFutRepository.existsById(99L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> cartaFutService.delete(99L));
    }

}
