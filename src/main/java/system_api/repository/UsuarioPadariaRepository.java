package system_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import system_api.model.UsuarioPadaria;

import java.util.Optional;

@Repository
public interface UsuarioPadariaRepository extends JpaRepository<UsuarioPadaria, Long> {

    Optional<UsuarioPadaria> findByUsername(String username);
}
