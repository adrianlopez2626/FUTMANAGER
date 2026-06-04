package com.futmanager.controller;

import com.futmanager.dto.EquipoDTO;
import com.futmanager.service.EquipoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoService equipoService;

    public EquipoController(EquipoService equipoService) {
        this.equipoService = equipoService;
    }

    @GetMapping
    public List<EquipoDTO> getAll() {
        return equipoService.findAll();
    }

    @GetMapping("/{id}")
    public EquipoDTO getById(@PathVariable Long id) {
        return equipoService.findById(id);
    }

    @PostMapping
    public ResponseEntity<EquipoDTO> create(@RequestBody EquipoDTO dto) {
        return ResponseEntity.ok(equipoService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipoDTO> update(@PathVariable Long id, @RequestBody EquipoDTO dto) {
        return ResponseEntity.ok(equipoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        equipoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
