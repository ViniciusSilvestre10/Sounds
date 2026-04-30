package com.exemplo.sounds.repository;

import com.exemplo.sounds.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.JpqlQueryBuilder;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {

    // O segredo está no 'f' minúsculo, velho!
    Optional<Artista> findByNomeContainingIgnoreCase(String artista);

}
