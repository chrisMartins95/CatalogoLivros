package com.aluracursos.desafio_literalura.repositorio;

import com.aluracursos.desafio_literalura.models.Livros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ILivrosRepository extends JpaRepository<Livros, Long> {
    Livros findByTitulo(String titulo);

    List<Livros> findByIdiomasContaining(String idioma);
}