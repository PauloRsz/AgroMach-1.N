package com.agromach.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO de DocumentoFazenda. Define contratos de entrada e saida usados na comunicacao entre frontend e backend.
 */
public final class DocumentoFazendaDto {

    private DocumentoFazendaDto() {
    }

    public record DocumentoFazendaRequest(
        @NotNull(message = "ID da fazenda e obrigatorio")
        Long fazendaId,

        @NotBlank(message = "CNPJ e obrigatorio")
        String cnpj,

        @NotBlank(message = "Inscricao estadual e obrigatoria")
        String inscricaoEstadual
    ) {
    }

    public record DocumentoFazendaResponse(
        Long id,
        Long fazendaId,
        String fazendaNome,
        String cnpj,
        String inscricaoEstadual
    ) {
    }
}
