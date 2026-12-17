# API de Produtos

Java 17+, Spring Boot, Spring Data JPA e banco H2 em memória.

## Como executar no Eclipse
1. File > Import > Maven > Existing Maven Projects e selecione a pasta `produtos-api`.
2. Aguarde o download das dependências.
3. Clique com o botão direito em `ProdutosApiApplication` > Run As > Java Application.

## Endpoints (http://localhost:8080)
| Método | URL | Sucesso | Erro |
|---|---|---|---|
| POST | /produtos | 201 | 400 |
| GET | /produtos | 200 | - |
| GET | /produtos/{codigo} | 200 | 404 |
| PUT | /produtos/{codigo} | 200 | 400 |
| DELETE | /produto/{codigo} | 200 | 400 |

Exemplo de JSON (o `codigo` é gerado automaticamente):

    { "nome": "Teclado", "preco": 149.90, "marca": "Logitech" }

## Testes
Importe `postman/produtos.postman_collection.json` no Postman.

## Banco de dados
http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:produtosdb`, usuário `sa`, sem senha).
