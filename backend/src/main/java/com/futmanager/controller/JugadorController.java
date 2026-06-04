package com.futmanager.controller;

import com.futmanager.dto.JugadorDTO;
import com.futmanager.service.JugadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;

    public JugadorController(JugadorService jugadorService) {
        this.jugadorService = jugadorService;
    }

    @GetMapping
    public List<JugadorDTO> getAll() {
        return jugadorService.findAll();
    }

    @GetMapping("/{id}")
    public JugadorDTO getById(@PathVariable Long id) {
        return jugadorService.findById(id);
    }

    @PostMapping
    public ResponseEntity<JugadorDTO> create(@RequestBody JugadorDTO dto) {
        return ResponseEntity.ok(jugadorService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JugadorDTO> update(@PathVariable Long id, @RequestBody JugadorDTO dto) {
        return ResponseEntity.ok(jugadorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jugadorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
