package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.RegiaoMonitorada;
import br.com.fiap.orbitguard.enums.TipoRisco;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegiaoMonitoradaRepository extends JpaRepository<RegiaoMonitorada, Long> {

    List<RegiaoMonitorada> findByCidadeIgnoreCase(String cidade);

    List<RegiaoMonitorada> findByTipoRiscoPrincipal(TipoRisco tipoRisco);

    List<RegiaoMonitorada> findByAtivaTrue();
}