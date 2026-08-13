# CryptoWatch

API REST feita em Spring Boot que busca dados de mercado de criptomoedas em tempo real na [CoinGecko](https://www.coingecko.com/en/api) e expõe isso através de um endpoint próprio.

Projeto que estou construindo pra praticar arquitetura backend, integração com API externa e conceitos de Spring Security — e também como parte do meu portfólio.

## Stack

- **Java 17**
- **Spring Boot 4.1** (Web MVC, Data JPA, Security, Validation)
- **Maven** (com wrapper — não precisa ter Maven instalado)
- **H2** (banco em memória, pra desenvolvimento local) / **PostgreSQL** (driver já incluído, pensando em produção)
- **RestClient** — cliente HTTP moderno do Spring, usado pra consumir a API da CoinGecko

## Arquitetura

O backend segue uma arquitetura em camadas:

```
controller/   → camada HTTP (endpoints REST)
service/      → regra de negócio / integração com a API externa
model/        → DTOs (formato de dado, desacoplado do JSON cru da CoinGecko)
exception/    → tratamento global de erros
config/       → configuração de infraestrutura (Security)
```

Essa separação deixa cada camada testável isoladamente e facilita trocar a fonte de dados, adicionar persistência ou mudar a API sem quebrar o resto.

## Rodando localmente

Pré-requisito: JDK 17+.

```bash
cd cryptowatch-backend
./mvnw spring-boot:run       # macOS/Linux
.\mvnw.cmd spring-boot:run   # Windows PowerShell
```

A API sobe em `http://localhost:8080`.

## Endpoint

### `GET /api/coins`

Retorna as 20 maiores criptomoedas por market cap, com preço atual e variação de 24h.

```json
[
  {
    "id": "bitcoin",
    "symbol": "btc",
    "name": "Bitcoin",
    "image": "https://coin-images.coingecko.com/coins/images/1/large/bitcoin.png",
    "current_price": 63370,
    "price_change_percentage_24h": -0.4
  }
]
```

Se a CoinGecko estiver fora do ar ou algo der errado, a API responde com um erro tratado (`GlobalExceptionHandler`) em vez de vazar stacktrace.

## Próximos passos

- [x] Tratamento global de erro (`@ControllerAdvice`) pra respostas de erro limpas
- [ ] Testes unitários (service) e de integração (`MockMvc`)
- [ ] Cache nas respostas, pra respeitar o rate limit da CoinGecko
- [ ] Persistir histórico de preços / watchlist de usuário (JPA + PostgreSQL)
- [ ] Profiles de configuração por ambiente (dev/prod)
- [ ] Documentação da API (OpenAPI/Swagger)
- [ ] Dockerfile
- [ ] Frontend (React)

## Status

Projeto em evolução constante enquanto estudo e monto meu portfólio.
