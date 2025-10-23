# Catálogo de Livros (Livraria API - Java Puro)

Este é um projeto simples que simula o backend de uma pequena livraria online. Ele expõe uma API RESTful para gerenciar um catálogo de livros (operações CRUD) e permite a busca por autor ou gênero.

O projeto foi desenvolvido inteiramente em **Java puro**, sem o uso de frameworks externos como Spring Boot. Ele utiliza o servidor HTTP embutido no Java (`com.sun.net.httpserver.HttpServer`) para lidar com as requisições.

## Funcionalidades

  * **CRUD completo** para livros (Criar, Ler, Atualizar, Deletar).
  * Listar todos os livros cadastrados.
  * Buscar um livro específico por ID.
  * Endpoint de busca para filtrar livros por **autor**.
  * Endpoint de busca para filtrar livros por **gênero**.
  * Simulação de banco de dados em memória (`HashMap`).

## Estrutura do Projeto

O projeto é composto por 4 arquivos principais:

1.  **`LivrariaServer.java`**: Classe principal que inicializa e configura o servidor HTTP na porta `8080`.
2.  **`LivroHandler.java`**: O "controlador" da aplicação. Ele processa as requisições HTTP (GET, POST, PUT, DELETE), analisa os parâmetros da URL e chama o DAO.
3.  **`LivroDAO.java`**: (Data Access Object) Camada de serviço que gerencia a lógica de negócios e a "base de dados" (um `HashMap` estático).
4.  **`Livro.java`**: O modelo (POJO) que representa a entidade `Livro`.

## Como Executar

1.  **Pré-requisito**: Ter o JDK (Java Development Kit) instalado.

2.  **Compilar**: Coloque todos os arquivos `.java` em suas devidas pastas (ex: `com/livraria/`). Navegue até o diretório raiz e compile os arquivos:

    ```bash
    javac com/livraria/*.java
    ```

3.  **Executar**: Inicie o servidor:

    ```bash
    java com.livraria.LivrariaServer
    ```

4.  O servidor estará rodando em `http://localhost:8080`.

##  Endpoints da API

A API responde no endpoint base: `http://localhost:8080/api/livros`

Como este projeto não usa um framework que processa JSON no corpo da requisição, todas as operações são feitas via **Query String** (parâmetros na URL).

-----

### **GET** `/api/livros`

Lista todos os livros no catálogo.

```bash
curl http://localhost:8080/api/livros
```

### **GET** `/api/livros?id={id}`

Busca um livro específico pelo seu ID.

```bash
curl http://localhost:8080/api/livros?id=1
```

### **GET** `/api/livros?autor={nome_do_autor}`

Busca livros por autor (sensível a maiúsculas/minúsculas no DAO, mas pode ser ajustado).

```bash
curl "http://localhost:8080/api/livros?autor=George%20Orwell"
```

### **GET** `/api/livros?genero={genero}`

Busca livros por gênero.

```bash
curl "http://localhost:8080/api/livros?genero=Fantasia"
```

-----

### **POST** `/api/livros`

Cria um novo livro. Todos os parâmetros são obrigatórios.

```bash
curl -X POST "http://localhost:8080/api/livros?titulo=Neuromancer&autor=William%20Gibson&genero=Cyberpunk&preco=55.00"
```

-----

### **PUT** `/api/livros`

Atualiza um livro existente. O `id` é obrigatório. Outros campos são opcionais.

```bash
# Atualiza apenas o preço do livro com ID 1
curl -X PUT "http://localhost:8080/api/livros?id=1&preco=69.99"

# Atualiza o título e o autor do livro com ID 3
curl -X PUT "http://localhost:8080/api/livros?id=3&titulo=1984%20(Edicao%20Especial)&autor=George%20Orwell"
```

-----

### **DELETE** `/api/livros`

Deleta um livro pelo seu ID. O `id` é obrigatório.

```bash
curl -X DELETE "http://localhost:8080/api/livros?id=2"
```