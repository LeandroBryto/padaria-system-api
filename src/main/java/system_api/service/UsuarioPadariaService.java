package system_api.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import system_api.enums.Role;
import system_api.model.UsuarioPadaria;
import system_api.repository.UsuarioPadariaRepository;

/**
 * Serviço (Módulo 0)
 * Implementa o UserDetailsService do Spring Security.
 * É responsável por carregar os dados do usuário (roles internas) a partir do
 * username extraído do JWT.
 */
@Service
@RequiredArgsConstructor
public class UsuarioPadariaService implements UserDetailsService {

    private final UsuarioPadariaRepository usuarioPadariaRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busca o usuário no banco de dados da padaria pelo username (que veio do JWT)
        return usuarioPadariaRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuário '" + username + "' não encontrado no banco de dados da Padaria.")
                );
    }

    /**
     * Método de inicialização para criar usuários de exemplo.
     * Em um sistema real, haveria um endpoint de admin para criar/mapear esses usuários.
     */
    @PostConstruct
    public void initDemoUsers() {
        // O usuário "admin" do login (Tarefa 1) recebe ROLE_ADMINISTRADOR (Tarefa 2)
        if (usuarioPadariaRepository.findByUsername("admin").isEmpty()) {
            usuarioPadariaRepository.save(new UsuarioPadaria("admin", Role.ROLE_ADMINISTRADOR));
        }
        if (usuarioPadariaRepository.findByUsername("caixa01").isEmpty()) {
            usuarioPadariaRepository.save(new UsuarioPadaria("caixa01", Role.ROLE_CAIXA));
        }
        if (usuarioPadariaRepository.findByUsername("gerente01").isEmpty()) {
            usuarioPadariaRepository.save(new UsuarioPadaria("gerente01", Role.ROLE_GERENTE));
        }
        if (usuarioPadariaRepository.findByUsername("padeiro01").isEmpty()) {
            usuarioPadariaRepository.save(new UsuarioPadaria("padeiro01", Role.ROLE_PADEIRO));
        }
    }
}