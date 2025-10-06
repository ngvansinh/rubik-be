package com.example.rubikbe.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pll_algorithms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PLL {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String type;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String algorithm;
    
    @Column
    private String image;
    
    @Column(columnDefinition = "TEXT")
    private String description;
}
