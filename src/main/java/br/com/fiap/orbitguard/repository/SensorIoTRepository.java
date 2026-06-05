package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.SensorIoT;
import br.com.fiap.orbitguard.enums.TipoSensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorIoTRepository extends JpaRepository<SensorIoT, Long> {

    Optional<SensorIoT> findByCodigoIdentificacao(String codigoIdentificacao);

    boolean existsByCodigoIdentificacao(String codigoIdentificacao);

    List<SensorIoT> findByRegiaoMonitoradaId(Long regiaoId);

    List<SensorIoT> findByTipoSensor(TipoSensor tipoSensor);

    List<SensorIoT> findByAtivoTrue();
}