package com.examen.parcial.ordenes_service.repository;


import com.examen.parcial.ordenes_service.model.Order;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {
    // Este permite que funcione el endpoint GET /ordenes/usuario/{id}
    List<Order> findByUsuarioId(String usuarioId);
}
