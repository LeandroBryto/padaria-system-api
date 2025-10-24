Docs da API - Uso Rápido

Pasta `docs/` criada automaticamente para documentar mudanças temporárias feitas para desabilitar segurança e para listar endpoints úteis ao frontend.

Arquivos gerados:
- `CLASSES_CHANGED.md` — resumo das alterações feitas e instruções para reverter.
- `ENDPOINTS.md` — lista parcial de endpoints extraída automaticamente (verifique e complemente).
- `classes/` — cópias das classes alteradas (`SecurityConfig.java`, `JwtAuthorizationFilter.java`, `TestSecurityConfig.java`).

Próximos passos sugeridos:
1. Validar os DTOs em `src/main/java/system_api/dto` para obter contratos request/response.
2. Gerar um OpenAPI/Swagger automaticamente (posso ajudar se desejar).
3. Reverter as alterações de segurança antes de deploy em ambientes de homologação/produção.
