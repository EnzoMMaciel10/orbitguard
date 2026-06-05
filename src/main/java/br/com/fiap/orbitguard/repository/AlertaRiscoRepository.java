package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.AlertaRisco;
import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.StatusAlerta;
import br.com.fiap.orbitguard.enums.TipoRisco;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertaRiscoRepository extends JpaRepository<AlertaRisco, Long> {

    List<AlertaRisco> findByRegiaoMonitoradaId(Long regiaoId);

    List<AlertaRisco> findByStatusAlerta(StatusAlerta statusAlerta);

    List<AlertaRisco> findByNivelRisco(NivelRisco nivelRisco);

    List<AlertaRisco> findByTipoRisco(TipoRisco tipoRisco);
}