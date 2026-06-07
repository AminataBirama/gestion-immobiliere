package com.immobilier.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "properties")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Property {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false)
    private String adresse;
    
    @Column(nullable = false)
    private String ville;
    
    @Column(nullable = false)
    private String codePostal;
    
    @Column(nullable = false)
    private String pays;
    
    @Column(nullable = false)
    private BigDecimal prix;
    
    @Column(nullable = false)
    private Integer surface;
    
    @Column(nullable = false)
    private Integer nombreChambres;
    
    @Column(nullable = false)
    private Integer nombreSallesBain;
    
    @Column(nullable = false)
    private String type; // MAISON, APPARTEMENT, TERRAIN, etc.
    
    @Column(nullable = false)
    private String statut; // DISPONIBLE, LOUE, VENTE, etc.
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User manager;
    
    @Column(name = "date_creation")
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    @Column(name = "date_modification")
    private LocalDateTime dateModification;
}