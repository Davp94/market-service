package com.blumbit.market_service.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter
@Entity  
@Builder
@Table (name = "roles")
public class Rol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)  
    private Integer id;

    @Column(length = 100, nullable = false)
    private String nombres;

    @Column(length = Integer.MAX_VALUE)
    private String descripcion;

    public Rol() {

    }

    public Rol(Integer id, String nombres, String descripcion) {
        this.id = id;
        this.nombres = nombres;
        this.descripcion = descripcion;
    }  

}
