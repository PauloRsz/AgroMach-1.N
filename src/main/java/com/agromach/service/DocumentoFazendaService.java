package com.agromach.service;

import com.agromach.dto.DocumentoFazendaDto;
import com.agromach.entity.DocumentoFazenda;
import com.agromach.entity.Fazenda;
import com.agromach.exception.ResourceNotFoundException;
import com.agromach.repository.DocumentoFazendaRepository;
import com.agromach.repository.FazendaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servico de negocio de DocumentoFazenda. Aplica regras funcionais e orquestra acesso a repositorios.
 */
@Service
@RequiredArgsConstructor
public class DocumentoFazendaService {

    private final DocumentoFazendaRepository documentoFazendaRepository;
    private final FazendaRepository fazendaRepository;

    @Transactional
    public DocumentoFazendaDto.DocumentoFazendaResponse create(DocumentoFazendaDto.DocumentoFazendaRequest request) {
        Fazenda fazenda = findFazendaById(request.fazendaId());

        DocumentoFazenda documento = DocumentoFazenda.builder()
            .fazenda(fazenda)
            .cnpj(request.cnpj())
            .inscricaoEstadual(request.inscricaoEstadual())
            .build();

        return toResponse(documentoFazendaRepository.save(documento));
    }

    @Transactional(readOnly = true)
    public List<DocumentoFazendaDto.DocumentoFazendaResponse> findAll() {
        return documentoFazendaRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public DocumentoFazendaDto.DocumentoFazendaResponse findById(Long id) {
        DocumentoFazenda documento = findEntityById(id);
        return toResponse(documento);
    }

    @Transactional
    public DocumentoFazendaDto.DocumentoFazendaResponse update(Long id, DocumentoFazendaDto.DocumentoFazendaRequest request) {
        DocumentoFazenda documento = findEntityById(id);
        Fazenda fazenda = findFazendaById(request.fazendaId());

        documento.setFazenda(fazenda);
        documento.setCnpj(request.cnpj());
        documento.setInscricaoEstadual(request.inscricaoEstadual());

        return toResponse(documentoFazendaRepository.save(documento));
    }

    @Transactional
    public void delete(Long id) {
        DocumentoFazenda documento = findEntityById(id);
        documentoFazendaRepository.delete(documento);
    }

    private DocumentoFazenda findEntityById(Long id) {
        return documentoFazendaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Documento de fazenda nao encontrado com ID " + id));
    }

    private Fazenda findFazendaById(Long id) {
        return fazendaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Fazenda nao encontrada com ID " + id));
    }

    private DocumentoFazendaDto.DocumentoFazendaResponse toResponse(DocumentoFazenda documento) {
        return new DocumentoFazendaDto.DocumentoFazendaResponse(
            documento.getId(),
            documento.getFazenda().getId(),
            documento.getFazenda().getNome(),
            documento.getCnpj(),
            documento.getInscricaoEstadual()
        );
    }
}
