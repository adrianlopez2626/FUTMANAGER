package com.futmanager.controller;

import com.futmanager.dto.CartaFutDTO;
import com.futmanager.service.CartaFutService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cartas")
public class CartaFutController {

    private final CartaFutService cartaFutService;

    public CartaFutController(CartaFutService cartaFutService) {
        this.cartaFutService = cartaFutService;
    }

    @GetMapping
    public List<CartaFutDTO> getAll() {
        return cartaFutService.findAll();
    }

    @GetMapping("/{id}")
    public CartaFutDTO getById(@PathVariable Long id) {
        return cartaFutService.findById(id);
    }

    @PostMapping
    public ResponseEntity<CartaFutDTO> create(@RequestBody CartaFutDTO dto) {
        return ResponseEntity.ok(cartaFutService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartaFutDTO> update(@PathVariable Long id, @RequestBody CartaFutDTO dto) {
        return ResponseEntity.ok(cartaFutService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cartaFutService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
