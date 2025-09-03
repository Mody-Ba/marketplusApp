package com.tradepro.marketplus.entity;

import jakarta.persistence.*;

@Entity
public class ProductImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String filename; // nom fichier
    private String url;      // url publique ou chemin

    @ManyToOne(fetch = FetchType.LAZY)
    private Product product;

    // getters / setters...
}
