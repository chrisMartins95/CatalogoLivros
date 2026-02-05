package com.aluracursos.desafio_literalura.repositorio;

import com.aluracursos.desafio_literalura.models.Autores;
import com.aluracursos.desafio_literalura.models.Livros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface IAutoresRepository extends JpaRepository<Autores, Long> {
    Autores findByNomeIgnoreCase(String nome);

    List<Autores> findByAnoNascimentoLessThanEqualAndAnoMorteGreaterThanEqual(int anoInicial, int anoFinal);
}