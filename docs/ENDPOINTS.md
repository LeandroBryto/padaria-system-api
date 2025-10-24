Documentação de Endpoints (extraído automaticamente)

Observação: extraído dos controllers em `src/main/java/system_api/controller` — revisar e complementar conforme necessário.

Resumo dos mapeamentos encontrados (amostra):

- /api/estoque
  - POST /entrada-manual
  - POST /perda
  - GET /alertas
  (classe: `EstoqueController`)

- /api/fornecedores
  - POST /
  - GET /
  (classe: `FornecedorController`)

- /api/caixa
  - POST /abrir
  - POST /fechar
  (classe: `CaixaController`)

- /api/fiscal
  - POST /nfc-e
  - GET /xmls
  (classe: `FiscalController`)

- /api/clientes
  - POST /
  - GET /{id}
  - GET /
  - PUT /{id}
  - DELETE /{id}
  - GET /{id}/historico
  (classe: `ClienteController`)

- /api/vendas
  (classe: `VendaController`) — ver arquivo para endpoints específicos

---
## Como testar (Postman / cURL)

Base:

- URL base (local): http://localhost:8080
- Headers comuns:
  - Content-Type: application/json
  - Accept: application/json
  - Authorization: (não necessário enquanto a segurança estiver temporariamente desabilitada)

Exemplos práticos:

1) Criar cliente

- Método: POST
- URL: http://localhost:8080/api/clientes
- Body (JSON):

```
{
  "nome": "João Silva",
  "cpf": "12345678900",
  "telefone": "(11) 99999-0000",
  "email": "joao@example.com"
}
```

Resposta esperada: 201 Created com o objeto `Cliente` criado (contendo `id`).

2) Buscar cliente por id

- Método: GET
- URL: http://localhost:8080/api/clientes/1

Resposta esperada: 200 OK com o `Cliente` (ou 404 se não existir).

3) Abrir caixa

- Método: POST
- URL: http://localhost:8080/api/caixa/abrir
- Body (JSON) — baseado em `AbrirCaixaDTO`:

```
{
  "valorAbertura": 100.00
}
```

Resposta esperada: 201 Created com o `TurnoCaixa` criado.

4) Fechar caixa

- Método: POST
- URL: http://localhost:8080/api/caixa/fechar
- Body: nenhum

Resposta esperada: 200 OK com `FechamentoCaixaDTO` (resumo do turno).

5) Entrada de estoque (manual)

- Método: POST
- URL: http://localhost:8080/api/estoque/entrada-manual
- Body (JSON) — baseado em `EntradaEstoqueDTO`:

```
{
  "produtoId": 5,
  "quantidade": 2.5
}
```

Resposta esperada: 200 OK (ou 201 dependendo da implementação) com o novo status do estoque.

6) Criar venda (exemplo simplificado)

- Método: POST
- URL: http://localhost:8080/api/vendas
- Body (JSON) — baseado em `CreateVendaDTO`:

```
{
  "clienteId": null,
  "itens": [
    { "produtoId": 10, "quantidade": 1 },
    { "produtoId": 11, "quantidade": 0.35 }
  ],
  "pagamentos": [
    { "forma": "DINHEIRO", "valor": 25.50 }
  ]
}
```

Resposta esperada: 201 Created com o objeto `Venda` criado (ou DTO correspondente).

## cURL (exemplos)

Criar cliente:

```
curl -X POST "http://localhost:8080/api/clientes" \
  -H "Content-Type: application/json" \
  -d "{ \"nome\": \"João Silva\", \"cpf\": \"12345678900\", \"telefone\": \"(11) 99999-0000\", \"email\": \"joao@example.com\" }"
```

Abrir caixa:

```
curl -X POST "http://localhost:8080/api/caixa/abrir" -H "Content-Type: application/json" -d "{ \"valorAbertura\": 100.00 }"
```

## Observação importante sobre endpoints que usam o usuário autenticado

Alguns controllers usam `@AuthenticationPrincipal` (ex.: `CaixaController#abrirCaixa` e `fecharCaixa`) ou `@PreAuthorize` nas rotas. Enquanto a segurança estiver temporariamente desabilitada, **duas situações podem ocorrer**:

- Se a aplicação não popula um `Authentication` no `SecurityContext`, a anotação `@AuthenticationPrincipal` poderá ser `null` e causar erro ao acessar `userDetails.getUsername()`.
- Em outros endpoints o `@PreAuthorize` não bloqueará enquanto `TestSecurityConfig` estiver liberando as rotas.

Workarounds para testar endpoints que dependem do usuário autenticado:

1) Reativar rapidamente a autenticação e usar um token válido (recomendado se você tiver o serviço de auth funcionando).

2) (Rápido para desenvolvimento) Modificar temporariamente o filtro `JwtAuthorizationFilter` para popular um `Authentication` fictício com roles de teste. Exemplo (trecho):

```java
// dentro de doFilterInternal quando em modo de teste
List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_CAIXA"));
UserDetails user = new org.springframework.security.core.userdetails.User("test", "", authorities);
UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(user, null, authorities);
SecurityContextHolder.getContext().setAuthentication(auth);
filterChain.doFilter(request, response);
```

Se quiser, eu implemento esse comportamento temporário para você (colocando-o atrás de uma flag ou profile `test`), assim `@AuthenticationPrincipal` estará disponível durante os testes no Postman.

## Próximos passos sugeridos

- Quer que eu adicione exemplos de request/response para todos os endpoints (a partir dos DTOs)?
- Quer que eu gere um OpenAPI (Swagger) automaticamente com as rotas e DTOs?
- Quer que eu implemente o `Authentication` fictício para facilitar testes de endpoints que usam `@AuthenticationPrincipal`?

Me diga qual opção prefere e eu continuo (posso implementar e validar localmente). 
