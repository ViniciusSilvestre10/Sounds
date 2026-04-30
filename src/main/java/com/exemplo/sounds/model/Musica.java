package com.exemplo.sounds.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "musica")
@Getter
@Setter
@NoArgsConstructor


public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String album;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "musica_artistas",
            joinColumns = @JoinColumn(name = "musica_id"),
            inverseJoinColumns = @JoinColumn(name = "artista_id")
    )
    private List<Artista> artista = new ArrayList<>();


}
