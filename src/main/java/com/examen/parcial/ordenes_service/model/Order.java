package com.examen.parcial.ordenes_service.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "ordenes")
public class Order {
    @Id
    private String id;
    private String productoId;
    private String usuarioId;
    private Integer cantidad;
    private Double total;
    private String estado; 
}
