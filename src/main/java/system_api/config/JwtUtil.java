package system_api.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {
    // A chave secreta é injetada do application.properties
    // DEVE ser a mesma chave usada para assinar o token na API de Login.
    private final SecretKey secretKey;
    private static final String SYSTEM_CLAIM_KEY = "systems";

    public JwtUtil(@Value("${jwt.secret.key}") String secretString) {
        if (secretString.getBytes(StandardCharsets.UTF_8).length < 32) {
            throw new IllegalArgumentException("JWT Secret Key deve ter pelo menos 32 bytes (256 bits)");
        }
        this.secretKey = Keys.hmacShaKeyFor(secretString.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Valida o token, extrai e retorna todos os "claims" (dados).
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Valida o token e verifica se não está expirado.
     */
    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);
            Date expiration = claims.getExpiration();
            return expiration != null && !expiration.before(new Date());
        } catch (Exception e) {
            // Token inválido (assinatura, formato, expirado)
            return false;
        }
    }

    /**
     * Extrai o 'subject' (geralmente o username) do token.
     */
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Extrai a claim personalizada "systems" do token.
     * Esta é a implementação da "Tarefa 1".
     */
    @SuppressWarnings("unchecked")
    public List<String> extractSystems(String token) {
        Claims claims = extractAllClaims(token);
        // A API de Login deve adicionar a claim "systems" como uma Lista de Strings
        return claims.get(SYSTEM_CLAIM_KEY, List.class);
    }
}
