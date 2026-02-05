package com.aluracursos.desafio_literalura.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "livros")
public class Livros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String titulo;

    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false)
    private Autores autor;

    @Column(name = "nome_autor")
    private String nomeAutor;

    @Column(name = "idiomas")
    private String idiomas;
    private double numeroDownloads;

    public Livros() {}

    public Livros(DadosLivros dadosLivros, Autores autor) {
        this.titulo = dadosLivros.titulo();
        setIdiomas(dadosLivros.languages());
        this.numeroDownloads = dadosLivros.numeroDownloads();
        this.nomeAutor = autor.getNome();
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autores getAutor() {
        return autor;
    }

    public void setAutor(Autores autor) {
        this.autor = autor;
    }

    public List<String> getIdiomas() {
        return Arrays.asList(idiomas.split(","));
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = String.join(",", idiomas);
    }

    public double getNumeroDownloads() {
        return numeroDownloads;
    }

    public void setNumeroDownloads(double numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }

    @Override
    public String toString() {
        return "--------------- LIVRO 📖 ---------------" + "\n" +
                "Título: " + titulo + "\n" +
                "Autor: " + nomeAutor + "\n" +
                "Idioma: " + idiomas + "\n" +
                "Número de downloads: " + numeroDownloads + "\n" +
                "------------------------------------" + "\n";
    }
}