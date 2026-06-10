package com.agromach.web;

import com.agromach.dto.DocumentoFazendaDto;
import com.agromach.entity.Usuario;
import com.agromach.service.DocumentoFazendaService;
import com.agromach.service.FazendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/documentos")
@RequiredArgsConstructor
public class DocumentoFazendaWebController {

    private final DocumentoFazendaService documentoFazendaService;
    private final FazendaService fazendaService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("documentos", documentoFazendaService.findAll());
        return "documentos/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("fazendas", fazendaService.findAll());
        model.addAttribute("documento", new DocumentoFazendaDto.DocumentoFazendaResponse(null, null, "", "", ""));
        return "documentos/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("documento", documentoFazendaService.findById(id));
        model.addAttribute("fazendas", fazendaService.findAll());
        return "documentos/form";
    }

    @PostMapping("/save")
    public String save(
            @RequestParam(required = false) Long id,
            @RequestParam Long fazendaId,
            @RequestParam String cnpj,
            @RequestParam String inscricaoEstadual) {

        DocumentoFazendaDto.DocumentoFazendaRequest request = new DocumentoFazendaDto.DocumentoFazendaRequest(fazendaId, cnpj, inscricaoEstadual);
        if (id == null) {
            documentoFazendaService.create(request);
        } else {
            documentoFazendaService.update(id, request);
        }
        return "redirect:/documentos";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        documentoFazendaService.delete(id);
        return "redirect:/documentos";
    }

    private Usuario currentUser() {
        return (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
