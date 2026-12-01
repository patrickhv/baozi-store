# Baozi Store - API REST

Trabalho de Desenvolvimento Web Back-End.
API REST simples (Java + Spring Boot + Spring Data JPA + MySQL) para controlar
clientes, produtos e pedidos da Baozi Store, uma loja de pãozinho chinês.

## Tecnologias
- Java 17
- Spring Boot 3.2.5 (Spring Web / Spring MVC)
- Spring Data JPA (Hibernate)
- MySQL 8
- Postman (testes)

## Estrutura
```
src/main/java/com/baozi/store
├── model        (Cliente, Produto, Pedido)
├── repository   (ClienteRepository, ProdutoRepository, PedidoRepository)
└── controller   (ClienteController, ProdutoController, PedidoController)
```

## Como rodar
1. Ter o MySQL rodando em `localhost:3306`.
2. Ajustar `spring.datasource.username` e `spring.datasource.password` em
   `src/main/resources/application.properties`. O banco `baozi_store` é criado automaticamente.
3. Rodar:
   ```
   mvn spring-boot:run
   ```
   (ou executar `BaoziStoreApplication` pela IDE). A API sobe em `http://localhost:8080`.

## Endpoints
| Entidade | POST (criar) | GET (listar) | GET por ID | DELETE |
|----------|--------------|--------------|------------|--------|
| Cliente  | `/clientes`  | `/clientes`  | `/clientes/{id}` | `/clientes/{id}` |
| Produto  | `/produtos`  | `/produtos`  | `/produtos/{id}` | `/produtos/{id}` |
| Pedido   | `/pedidos`   | `/pedidos`   | `/pedidos/{id}`  | `/pedidos/{id}`  |

