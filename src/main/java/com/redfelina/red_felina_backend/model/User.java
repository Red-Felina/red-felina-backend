package com.redfelina.red_felina_backend.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "users")   
public class User {

    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;
    private String email;
    private String password;

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    public User() {}

}