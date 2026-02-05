package com.aluracursos.desafio_literalura.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}