package com.exemplo.sounds.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artista")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = "musicas")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoArtista tipo;

    @ManyToMany(mappedBy = "artista", fetch = FetchType.EAGER)
    List<Musica> musicas = new ArrayList<>();


}
