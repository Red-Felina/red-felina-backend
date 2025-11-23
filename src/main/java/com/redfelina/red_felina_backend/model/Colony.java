package com.redfelina.red_felina_backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "colonies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Colony {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;          
    private String location;      

    @Column(length = 500)
    private String description;   
}