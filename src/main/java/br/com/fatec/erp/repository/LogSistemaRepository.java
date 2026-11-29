package br.com.fatec.erp.repository;

import br.com.fatec.erp.model.LogSistema;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LogSistemaRepository extends JpaRepository<LogSistema, Long> {
    List<LogSistema> findTop200ByOrderByDataHoraDescIdDesc();
}
