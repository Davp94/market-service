package com.blumbit.market_service.entities;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Entity
@Table(name = "role_user")
public class RolUsuario {

    @Id 
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    private Instant createdAt;

    private boolean isActive;

    @ManyToOne(optional = false) 
    private Usuario usuario;

    @ManyToOne(optional = false)
    private Rol rol;

}
