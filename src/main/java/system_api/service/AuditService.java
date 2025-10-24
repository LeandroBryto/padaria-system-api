package system_api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import system_api.model.LogAuditoria;
import system_api.repository.LogAuditoriaRepository;

/**
 * Serviço (Módulo 0)
 * Serviço centralizado para registrar logs de auditoria.
 */
@Service
@RequiredArgsConstructor
public class AuditService {

    private final LogAuditoriaRepository logAuditoriaRepository;

    /**
     * Registra uma ação de auditoria.
     * @param username O usuário que executou a ação (vindo do SecurityContext).
     * @param action A descrição da ação (ex: "Cancelou venda ID: 5").
     */
    public void logAction(String username, String action) {
        try {
            LogAuditoria log = new LogAuditoria(username, action);
            logAuditoriaRepository.save(log);
        } catch (Exception e) {
            // Não deve falhar a operação principal se o log falhar
            System.err.println("Falha ao salvar log de auditoria: " + e.getMessage());
        }
    }
}
