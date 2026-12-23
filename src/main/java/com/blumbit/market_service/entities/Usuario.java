package com.blumbit.market_service.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Table(name = "users")
public class Usuario {
    @Id 
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;

    @Column(length = 50, nullable = false, unique = true, name = "name")
    private String nombre;

    @Column(length = 100, nullable = false, unique = true, name = "email")
    private String correo;

    @Column (length = 250, nullable = false)
    private String password;

    @OneToMany(mappedBy = "usuario", fetch = FetchType.EAGER)
    private List<RolUsuario> rolesUsuario = new ArrayList<>();

    @OneToMany(mappedBy = "usuario", fetch = FetchType.EAGER)
    private List<SucursalUsuario> sucursalesUsuario = new ArrayList<>();
}
