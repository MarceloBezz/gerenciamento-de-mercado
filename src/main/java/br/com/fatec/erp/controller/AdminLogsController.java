package br.com.fatec.erp.controller;

import br.com.fatec.erp.security.UsuarioSecurity;
import br.com.fatec.erp.service.AuditoriaService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/logs")
public class AdminLogsController {
    private final AuditoriaService auditoriaService;

    public AdminLogsController(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @GetMapping
    public String listar(@AuthenticationPrincipal UsuarioSecurity usuarioSecurity,
                         @RequestParam(required = false) LocalDate de,
                         @RequestParam(required = false) LocalDate ate,
                         @RequestParam(required = false) String usuario,
                         @RequestParam(required = false) String acao,
                         Model model) {
        model.addAttribute("usuario", usuarioSecurity.getUsuario());
        model.addAttribute("logs", auditoriaService.listarRecentes(de, ate, usuario, acao));
        model.addAttribute("de", de);
        model.addAttribute("ate", ate);
        model.addAttribute("usuarioFiltro", usuario);
        model.addAttribute("acaoFiltro", acao);
        return "admin/logs";
    }
}
