package br.com.fatec.erp.service;

import br.com.fatec.erp.model.LogSistema;
import br.com.fatec.erp.model.Usuario;
import br.com.fatec.erp.model.dto.LogSistemaDTO;
import br.com.fatec.erp.repository.LogSistemaRepository;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@Service
public class AuditoriaService {
    private static final ZoneId FUSO_HORARIO = ZoneId.of("America/Sao_Paulo");
    private static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").withZone(FUSO_HORARIO);

    private final LogSistemaRepository logSistemaRepository;

    public AuditoriaService(LogSistemaRepository logSistemaRepository) {
        this.logSistemaRepository = logSistemaRepository;
    }

    public void registrar(Usuario usuario, String acao, String detalhes) {
        String nomeUsuario = usuario == null ? null : usuario.getNome();
        String detalheSeguro = detalhes == null || detalhes.isBlank() ? "Ação concluída." : detalhes;
        logSistemaRepository.save(new LogSistema(nomeUsuario, acao, detalheSeguro));
    }

    public List<LogSistemaDTO> listarRecentes(LocalDate de, LocalDate ate, String usuario, String acao) {
        var inicio = de == null ? null : de.atStartOfDay(FUSO_HORARIO).toInstant();
        var fim = ate == null ? null : ate.plusDays(1).atStartOfDay(FUSO_HORARIO).toInstant();
        var usuarioNormalizado = usuario == null || usuario.isBlank()
                ? null : usuario.trim().toLowerCase(Locale.ROOT);
        var acaoNormalizada = acao == null || acao.isBlank()
                ? null : acao.trim().toLowerCase(Locale.ROOT);

        return logSistemaRepository.findTop200ByOrderByDataHoraDescIdDesc().stream()
                .filter(log -> inicio == null || !log.getDataHora().isBefore(inicio))
                .filter(log -> fim == null || log.getDataHora().isBefore(fim))
                .filter(log -> usuarioNormalizado == null || log.getUsuarioNome() != null
                        && log.getUsuarioNome().toLowerCase(Locale.ROOT).contains(usuarioNormalizado))
                .filter(log -> acaoNormalizada == null || log.getAcao().toLowerCase(Locale.ROOT).equals(acaoNormalizada))
                .map(log -> new LogSistemaDTO(
                        FORMATO_DATA_HORA.format(log.getDataHora()),
                        log.getUsuarioNome() == null || log.getUsuarioNome().isBlank()
                                ? "Não identificado" : log.getUsuarioNome(),
                        log.getAcao(),
                        log.getDetalhes()))
                .toList();
    }
}
