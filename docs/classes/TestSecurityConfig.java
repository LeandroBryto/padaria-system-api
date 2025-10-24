// Cópia da versão atual de TestSecurityConfig.java usada para documentação

package system_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuração de segurança para testes - DESABILITA COMPLETAMENTE A SEGURANÇA
 * 
 * Esta configuração é ativada automaticamente e sobrescreve a configuração principal
 * para permitir testes fáceis no Postman sem necessidade de autenticação.
 * 
 * IMPORTANTE: REMOVER EM PRODUÇÃO!
 */
@Configuration
@EnableWebSecurity
public class TestSecurityConfig {

    @Bean
    @Primary // Garante que esta configuração terá prioridade
    public SecurityFilterChain testSecurityFilterChain(HttpSecurity http) throws Exception {
        // 🔓 CONFIGURAÇÃO DE TESTE - TODAS AS ROTAS LIBERADAS
        http
            .securityMatcher("/**") // Configura para todas as rotas
            .csrf(AbstractHttpConfigurer::disable)
            .cors(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // 🔓 Libera TODAS as rotas
            )
            .formLogin(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)
            .sessionManagement(AbstractHttpConfigurer::disable);

        return http.build();
    }
}
