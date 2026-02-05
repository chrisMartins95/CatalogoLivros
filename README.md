# Desafio Literalura

Este projeto, chamado "Desafio Literalura", foi realizado como parte da formação no programa Oracle Next Education (Oracle ONE). É uma aplicação de console em Java que permite aos usuários buscar livros por título, listar livros e autores registrados, listar autores vivos em um determinado ano, listar livros por idioma, ver os 10 livros mais baixados e obter estatísticas.

## Descrição do projeto
O projeto utiliza Java como linguagem de programação, Spring Boot como framework e Maven para a gestão de dependências. A estrutura do projeto segue a estrutura padrão do Maven e está organizada em vários pacotes, incluindo models, repositórios e serviços.

A aplicação consome a API do Gutendex para obter dados de livros e autores, e então converte esses dados em objetos de modelo que podem ser manipulados dentro da aplicação. Os dados dos livros e autores são armazenados em um banco de dados, o que permite aos usuários realizar buscas e obter estatísticas.

A comunicação com a aplicação é realizada através do console, com o seguinte menu:

                    1 - Buscar livros por título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em um determinado ano
                    5 - Listar livros por idioma
                    6 - Top 10 livros mais baixados
                    7 - Obter estatísticas
                    0 - Sair

## Organização do código
O projeto segue a estrutura padrão do Maven e está organizado em vários pacotes:

- `com.aluracursos.desafio_literalura.models`: Contém as classes de modelo para Dados, Livros, DadosLivros, Autores e DadosAutores.
  - Dados.java: Record que faz a conexão entre a lista de livros (a qual está contida no array "results") do Json e a aplicação.
  - DadosLivros.java: Record que faz a conexão entre os dados dos livros do Json e as variáveis da aplicação.
  - DadosAutores.java: Record que faz a conexão entre os dados dos autores de cada livro do Json (os autores e seus dados estão dentro de outro array) e a aplicação.
  - Livros.java: Classe que define os atributos dos livros e cria sua respectiva tabela no banco de dados. Tem conexão ManyToOne com o modelo Autores.
  - Autores.java: Classe que define os atributos dos autores e cria sua respectiva tabela no banco de dados. Tem relação OneToMany com o modelo Livros.

- `com.aluracursos.desafio_literalura.repositorio`: Contém as interfaces de repositório para interagir com o banco de dados.
  -  IAutoresRepository.java: Repositório para fazer consultas e buscas relacionadas com os autores no banco de dados.
  -  ILivrosRepository.java: Repositório para fazer consultas e buscas relacionadas com os livros no banco de dados.

- `com.aluracursos.desafio_literalura.service`: Contém as classes de serviço para consumir a API do Gutendex e converter os dados.
  - ConsumoApi.java: Se encarrega de obter os dados da API por meio do link fornecido, e devolve os dados como Json.
  - ConverteDados.java: Se encarrega de converter o Json em uma classe (modelo) genérica.
  - IConverteDados.java: Esta interface se encarrega de definir o tipo de dado genérico.

- `com.aluracursos.desafio_literalura.principal`: Contém a classe Principal que gerencia a lógica principal da aplicação.
  - Principal.java: É a classe principal da aplicação que gerencia a interação com o usuário e a execução das funcionalidades, e cada opção mostrada no menu é realizada com seu próprio método interno, igualmente definido em principal.

Além disso, contamos com:
- As dependências necessárias:
  - Jackson Dataformat
  - Jackson Core
  - Spring Data JPA
  - PostgreSQL Driver
- A classe de inicialização `DesafioLiteraluraApplication`, encarregada de iniciar a aplicação, criar o contexto do Spring e executar a lógica principal da aplicação através da classe Principal.
- A declaração e configuração do banco de dados no arquivo `application.properties`


## Como usar a aplicação
**Clonar o repositório**

Para começar, você precisa clonar o repositório em sua máquina local. Você pode fazer isso utilizando o seguinte comando no seu terminal:
`git clone https://github.com/chrisMartins95/CatalogoLivros.git`

Ou se preferir, você pode pressionar o botão verde `code<>` do repositório e baixar os arquivos como ZIP

1. Configurar o banco de dados

A aplicação utiliza um banco de dados PostgreSQL. Você deverá criar um banco de dados local e configurar as credenciais do banco de dados no arquivo src/main/resources/application.properties. Substitua ${DB_HOST}, ${DB_NAME_LITERALURA} ${DB_USER} e ${DB_PASSWORD} com seus próprios valores (Pode ser no mesmo arquivo properties, ou criando suas próprias variáveis de ambiente).
- DB_HOST: o nome do seu host (se o banco de dados estiver no seu computador, coloque localhost).
- DB_NAME_LITERALURA: o nome do seu banco de dados.
- DB_USER: o nome do usuário do banco de dados (por padrão, postgres colocará o nome de "postgres").
- DB_PASSWORD: a senha que você definiu para o PostgreSQL

2. Compilar e executar a aplicação

A aplicação utiliza Maven para a gestão de dependências. Você pode compilar e executar a aplicação utilizando os seguintes comandos no seu terminal:
```bash
cd CatalogoLivros
mvn clean install
mvn spring-boot:run
```

Isso compilará a aplicação e a iniciará.
Da mesma forma, se preferir executá-la a partir de uma IDE como IntelliJ por exemplo, só precisa abrir o projeto e executar a classe DesafioLiteraluraApplication.

3. Interagir com a aplicação

Uma vez que a aplicação esteja em execução, você pode interagir com ela através do console. Será apresentado um menu com várias opções para buscar livros, listar livros e autores registrados, listar autores vivos em um determinado ano, listar livros por idioma, ver os 10 livros mais baixados e obter estatísticas. Simplesmente siga as instruções na tela para interagir com a aplicação.

## Tecnologias utilizadas
- Java SE17
- Maven
- Spring Boot V3.3.0
- Para o desenvolvimento do código, foi usado a IDE IntelliJ
- Para o banco de dados, foi usado PostgreSQL

## Autor

**Christian Martins**
- GitHub: [@chrisMartins95](https://github.com/chrisMartins95)
- Repositório: [CatalogoLivros](https://github.com/chrisMartins95/CatalogoLivros.git)

## Estado do projeto

Finalizado.

## Licenças

MIT License.