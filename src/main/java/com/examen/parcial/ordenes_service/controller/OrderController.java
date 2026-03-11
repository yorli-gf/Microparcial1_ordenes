package com.examen.parcial.ordenes_service.controller;

import com.examen.parcial.ordenes_service.model.Order;
import com.examen.parcial.ordenes_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordenes")
@RequiredArgsConstructor
@Slf4j
public class OrderController {
    private final OrderRepository repository;

    @PostMapping // POST /ordenes
    public Order create(@RequestBody Order o) { 
        log.info("Orden generada");
        return repository.save(o); 
    }

    @GetMapping("/{id}") // GET /ordenes/{id}
    public Order getById(@PathVariable String id) { return repository.findById(id).orElse(null); }

    @GetMapping("/usuario/{usuarioId}") // GET /ordenes/usuario/{usuarioId}
    public List<Order> getByUsuario(@PathVariable String usuarioId) { 
        log.info("Filtrando historial de órdenes para el usuario: {}", usuarioId);
        

        return repository.findByUsuarioId(usuarioId); 
    }

    @PutMapping("/{id}/status") // PUT /ordenes/{id}/status
    public Order updateStatus(@PathVariable String id, @RequestBody String status) {
        Order o = repository.findById(id).orElseThrow();
        o.setEstado(status);
        return repository.save(o);
    }
}
