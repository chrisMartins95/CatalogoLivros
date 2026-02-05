package com.aluracursos.desafio_literalura.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
public class Autores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private int anoNascimento;
    private int anoMorte;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livros> livros = new ArrayList<>();

    public Autores(DadosAutores dadosAutores) {
        this.nome = dadosAutores.nomeAutor();
        this.anoNascimento = dadosAutores.anoNascimento();
        this.anoMorte = dadosAutores.anoMorte();
    }

    public Autores() {}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public int getAnoMorte() {
        return anoMorte;
    }

    public void setAnoMorte(int anoMorte) {
        this.anoMorte = anoMorte;
    }

    public List<Livros> getLivros() {
        return livros;
    }

    public void setLivros(List<Livros> livros) {
        this.livros = livros;
    }

    @Override
    // Obter apenas o título dos livros
    public String toString() {
        StringBuilder livrosTitulos = new StringBuilder();
        for (Livros livro : livros) {
            livrosTitulos.append(livro.getTitulo()).append(", ");
        }

        // Eliminar a última vírgula e espaço
        if (livrosTitulos.length() > 0) {
            livrosTitulos.setLength(livrosTitulos.length() - 2);
        }

        return  "--------------- AUTOR 👨‍🏫 ---------------" + "\n" +
                "Autor: " + nome + "\n" +
                "Data de nascimento: " + anoNascimento + "\n" +
                "Data de falecimento: " + anoMorte + "\n" +
                "Livros: " + livrosTitulos + "\n";
    }
}