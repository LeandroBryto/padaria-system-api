Documentação: Classes alteradas

Arquivos modificados para desabilitar temporariamente a segurança e facilitar testes no Postman.

Arquivos alterados:
- src/main/java/system_api/config/SecurityConfig.java
- src/main/java/system_api/config/JwtAuthorizationFilter.java
- src/main/java/system_api/config/TestSecurityConfig.java

Resumo das alterações:
- `SecurityConfig.java`:
  - Altere o bean `securityFilterChain` para usar `securityMatcher("/api/**")` e deixar a configuração comentada como fallback. Isso evita conflito com a configuração de teste que libera todas as rotas.

- `JwtAuthorizationFilter.java`:
  - O método `doFilterInternal` foi simplificado para permitir que todas as requisições passem sem validação do JWT (apenas para testes). Dependências e validações foram removidas temporariamente.

- `TestSecurityConfig.java`:
  - Adicionada uma configuração com `@Primary` que intercepta `/**` e permite todas as requisições (`.anyRequest().permitAll()`) para testes locais.

Instruções para reverter (recomendações):
1. Remover `TestSecurityConfig.java` ou desativar sua `@Configuration` no ambiente de produção.
2. Restaurar o método `doFilterInternal` original em `JwtAuthorizationFilter.java` (reinstalar validação do token e autenticação no contexto).
3. Reativar e ajustar `SecurityConfig.java` (remover `securityMatcher` se necessário) e, se desejar, re-habilitar `@EnableMethodSecurity`.

Aviso: Essas mudanças só devem ser usadas em desenvolvimento/local. Não aplicar em produção.
