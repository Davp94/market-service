package com.blumbit.market_service.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@Entity  
@AllArgsConstructor 
@NoArgsConstructor 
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

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "permiso_role",
        joinColumns = @JoinColumn(name = "role_id"),
        inverseJoinColumns = @JoinColumn(name="permiso_id")
    ) 
    private Set<Permiso> permisos = new HashSet<>();

}
