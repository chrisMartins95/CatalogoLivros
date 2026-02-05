package com.aluracursos.desafio_literalura.principal;

import com.aluracursos.desafio_literalura.models.*;
import com.aluracursos.desafio_literalura.repositorio.IAutoresRepository;
import com.aluracursos.desafio_literalura.repositorio.ILivrosRepository;
import com.aluracursos.desafio_literalura.service.ConsumoApi;
import com.aluracursos.desafio_literalura.service.ConverteDados;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoApi consumoApi = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final static String URL_BASE = "https://gutendex.com/books/?search=";

    private IAutoresRepository autoresRepository;
    private ILivrosRepository livrosRepository;

    public Principal(IAutoresRepository autoresRepository, ILivrosRepository livrosRepository) {
        this.autoresRepository = autoresRepository;
        this.livrosRepository = livrosRepository;
    }

    public void mostraMenu() {
        var opcao = -1;
        System.out.println("Bem-vindo! Por favor, selecione uma opção: ");
        while (opcao != 0) {
            var menu = """
                    1 - | Buscar livros por título | 📕
                    2 - | Listar livros registrados | ✍️
                    3 - | Listar autores registrados | 👨‍🏫
                    4 - | Listar autores vivos em um determinado ano | ⌛
                    5 - | Listar livros por idioma | ℹ️
                    6 - | Top 10 livros mais baixados | 🔝
                    7 - | Obter estatísticas | 📊
                    0 - | Sair | 👋
                    """;
            System.out.println(menu);
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    adicionarLivros();
                    break;
                case 2:
                    livrosRegistrados();
                    break;
                case 3:
                    autoresRegistrados();
                    break;
                case 4:
                    autoresPorAno();
                    break;
                case 5:
                    listarPorIdioma();
                    break;
                case 6:
                    topDezLivros();
                    break;
                case 7:
                    estatisticasApi();
                    break;
                case 0:
                    System.out.println("Fechando aplicação...");
                    break;

                default:
                    System.out.println("Opção não válida, tente novamente");
            }

        }
    }

    private Dados getDadosLivros() {
        var nomeLivro = teclado.nextLine();
        var json = consumoApi.obterDados(URL_BASE + nomeLivro.replace(" ", "+"));
        Dados dadosLivros = conversor.obterDados(json, Dados.class);
        return dadosLivros;
    }

    private Livros criarLivro(DadosLivros dadosLivros, Autores autor) {
        if (autor != null) {
            return new Livros(dadosLivros, autor);
        } else {
            System.out.println("O autor é null, não é possível criar o livro");
            return null;
        }
    }

    private void adicionarLivros() {
        System.out.println("Digite o livro que deseja buscar: ");
        Dados dados = getDadosLivros();
        if (!dados.resultados().isEmpty()) {
            DadosLivros dadosLivro = dados.resultados().get(0);
            DadosAutores dadosAutores = dadosLivro.autor().get(0);
            Livros livro = null;
            Livros livroRepositorio = livrosRepository.findByTitulo(dadosLivro.titulo());
            if (livroRepositorio != null) {
                System.out.println("Este livro já se encontra na base de dados");
                System.out.println(livroRepositorio.toString());
            } else {
                Autores autorRepositorio = autoresRepository.findByNomeIgnoreCase(dadosLivro.autor().get(0).nomeAutor());
                if (autorRepositorio != null) {
                    livro = criarLivro(dadosLivro, autorRepositorio);
                    livrosRepository.save(livro);
                    System.out.println("----- LIVRO ADICIONADO -----\n");
                    System.out.println(livro);
                } else {
                    Autores autor = new Autores(dadosAutores);
                    autor = autoresRepository.save(autor);
                    livro = criarLivro(dadosLivro, autor);
                    livrosRepository.save(livro);
                    System.out.println("----- LIVRO ADICIONADO -----\n");
                    System.out.println(livro);
                }
            }
        } else {
            System.out.println("O livro não existe na API do Gutendex, insira outro");
        }
    }

    private void livrosRegistrados() {
        List<Livros> livros = livrosRepository.findAll();
        if (livros.isEmpty()) {
            System.out.println("Não há livros registrados");
            return;
        }
        System.out.println("----- OS LIVROS REGISTRADOS SÃO: -----\n");
        livros.stream()
                .sorted(Comparator.comparing(Livros::getTitulo))
                .forEach(System.out::println);
    }

    private void autoresRegistrados() {
        List<Autores> autores = autoresRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("Não há autores registrados");
            return;
        }
        System.out.println("----- OS AUTORES REGISTRADOS SÃO: -----\n");
        autores.stream()
                .sorted(Comparator.comparing(Autores::getNome))
                .forEach(System.out::println);
    }

    private void autoresPorAno() {
        System.out.println("Digite o ano que deseja buscar: ");
        var ano = teclado.nextInt();
        teclado.nextLine();
        if (ano < 0) {
            System.out.println("O ano não pode ser negativo, tente novamente");
            return;
        }
        List<Autores> autoresPorAno = autoresRepository.findByAnoNascimentoLessThanEqualAndAnoMorteGreaterThanEqual(ano, ano);
        if (autoresPorAno.isEmpty()) {
            System.out.println("Não há autores registrados nesse ano");
            return;
        }
        System.out.println("----- OS AUTORES VIVOS REGISTRADOS NO ANO " + ano + " SÃO: -----\n");
        autoresPorAno.stream()
                .sorted(Comparator.comparing(Autores::getNome))
                .forEach(System.out::println);
    }

    private void listarPorIdioma() {
        System.out.println("Digite o idioma que deseja buscar: ");
        String menu = """
                es - Espanhol
                en - Inglês
                fr - Francês
                pt - Português
                """;
        System.out.println(menu);
        var idioma = teclado.nextLine();
        if (!idioma.equals("es") && !idioma.equals("en") && !idioma.equals("fr") && !idioma.equals("pt")) {
            System.out.println("Idioma não válido, tente novamente");
            return;
        }
        List<Livros> livrosPorIdioma = livrosRepository.findByIdiomasContaining(idioma);
        if (livrosPorIdioma.isEmpty()) {
            System.out.println("Não há livros registrados nesse idioma");
            return;
        }
        System.out.println("----- OS LIVROS REGISTRADOS NO IDIOMA SELECIONADO SÃO: -----\n");
        livrosPorIdioma.stream()
                .sorted(Comparator.comparing(Livros::getTitulo))
                .forEach(System.out::println);
    }

    private void topDezLivros() {
        System.out.println("De onde você quer obter os livros mais baixados?");
        String menu = """
                1 - Gutendex
                2 - Base de dados
                """;
        System.out.println(menu);
        var opcao = teclado.nextInt();
        teclado.nextLine();

        if (opcao == 1) {
            System.out.println("----- OS 10 LIVROS MAIS BAIXADOS NO GUTENDEX SÃO: -----\n");
            var json = consumoApi.obterDados(URL_BASE);
            Dados dados = conversor.obterDados(json, Dados.class);
            List<Livros> livros = new ArrayList<>();
            for (DadosLivros dadosLivros : dados.resultados()) {
                Autores autor = new Autores(dadosLivros.autor().get(0));
                Livros livro = new Livros(dadosLivros, autor);
                livros.add(livro);
            }
            livros.stream()
                    .sorted(Comparator.comparing(Livros::getNumeroDownloads).reversed())
                    .limit(10)
                    .forEach(System.out::println);
        } else if (opcao == 2) {
            System.out.println("----- OS 10 LIVROS MAIS BAIXADOS NA BASE DE DADOS SÃO: -----\n");
            List<Livros> livros = livrosRepository.findAll();
            if (livros.isEmpty()) {
                System.out.println("Não há livros registrados");
                return;
            }
            livros.stream()
                    .sorted(Comparator.comparing(Livros::getNumeroDownloads).reversed())
                    .limit(10)
                    .forEach(System.out::println);
        } else {
            System.out.println("Opção não válida, tente novamente");
        }
    }

    private void estatisticasApi() {
        System.out.println("De onde você quer obter as estatísticas: ");
        String menu = """
                1 - Gutendex
                2 - Base de dados
                """;
        System.out.println(menu);
        var opcao = teclado.nextInt();
        teclado.nextLine();

        if (opcao == 1) {
            System.out.println("----- ESTATÍSTICAS DE DOWNLOADS NO GUTENDEX -----\n");
            var json = consumoApi.obterDados(URL_BASE);
            Dados dados = conversor.obterDados(json, Dados.class);
            DoubleSummaryStatistics estatisticas = dados.resultados().stream()
                    .collect(Collectors.summarizingDouble(DadosLivros::numeroDownloads));
            System.out.println("📈 Livro com mais downloads: " + estatisticas.getMax());
            System.out.println("📉 Livro com menos downloads: " + estatisticas.getMin());
            System.out.println("📊 Média de downloads: " + estatisticas.getAverage());
            System.out.println("\n");
        } else if (opcao == 2) {
            System.out.println("----- ESTATÍSTICAS DE DOWNLOADS NA BASE DE DADOS -----\n");
            List<Livros> livros = livrosRepository.findAll();
            if (livros.isEmpty()) {
                System.out.println("Não há livros registrados");
                return;
            }
            DoubleSummaryStatistics estatisticas = livros.stream()
                    .collect(Collectors.summarizingDouble(Livros::getNumeroDownloads));
            System.out.println("📈 Livro com mais downloads: " + estatisticas.getMax());
            System.out.println("📉 Livro com menos downloads: " + estatisticas.getMin());
            System.out.println("📊 Média de downloads: " + estatisticas.getAverage());
            System.out.println("\n");
        } else {
            System.out.println("Opção não válida, tente novamente");
        }
    }
}