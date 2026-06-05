package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.Ocorrencia;
import br.com.fiap.orbitguard.enums.StatusOcorrencia;
import br.com.fiap.orbitguard.enums.TipoOcorrencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {

    List<Ocorrencia> findByUsuarioId(Long usuarioId);

    List<Ocorrencia> findByRegiaoMonitoradaId(Long regiaoId);

    List<Ocorrencia> findByAlertaRiscoId(Long alertaId);

    List<Ocorrencia> findByStatusOcorrencia(StatusOcorrencia statusOcorrencia);

    List<Ocorrencia> findByTipoOcorrencia(TipoOcorrencia tipoOcorrencia);
}