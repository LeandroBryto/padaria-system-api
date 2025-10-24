package system_api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * DTO (Módulo 3)
 * DTO para criar uma Ordem de Produção.
 */
public record CriarOrdemProducaoDTO(
        @NotNull
        Long receitaId,

        @DecimalMin("0.1")
        double quantidadeProduzir,

        @NotNull
        @Future(message = "A data meta deve ser no futuro")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        LocalDateTime dataMeta // Ex: "2025-10-30T06:00:00"
) {}