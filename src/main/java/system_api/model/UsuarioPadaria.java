package system_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import system_api.enums.Role;

import java.util.Collection;
import java.util.List;

/**
 * Entidade (Módulo 0)
 * Mapeia o usuário do JWT (username) para suas permissões internas (Role) na padaria.
 */
@Entity
@Data
@NoArgsConstructor
public class UsuarioPadaria implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String username; // Username vindo do JWT (subject)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private boolean enabled = true;
    private boolean accountLocked = false;

    public UsuarioPadaria(String username, Role role) {
        this.username = username;
        this.role = role;
    }

    // --- Implementação do UserDetails ---

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Retorna a role interna (ex: "ROLE_CAIXA")
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public String getPassword() {
        return null; // Não armazenamos senha, a autenticação é via JWT
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !accountLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}
