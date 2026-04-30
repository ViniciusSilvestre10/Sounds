package com.exemplo.sounds.repository;

import com.exemplo.sounds.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaRepository extends JpaRepository<Musica, Long> {

    List<Musica> findByNomeContainingIgnoreCase(String nome);
}
