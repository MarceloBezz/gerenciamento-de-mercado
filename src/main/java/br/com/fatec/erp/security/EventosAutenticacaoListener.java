package br.com.fatec.erp.security;

import br.com.fatec.erp.service.AuditoriaService;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
public class EventosAutenticacaoListener {
    private final AuditoriaService auditoriaService;

    public EventosAutenticacaoListener(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @EventListener
    public void registrarLogin(AuthenticationSuccessEvent evento) {
        if (evento.getAuthentication().getPrincipal() instanceof UsuarioSecurity usuarioSecurity) {
            auditoriaService.registrar(usuarioSecurity.getUsuario(), "Login realizado", "Acesso realizado com sucesso.");
        }
    }
}
