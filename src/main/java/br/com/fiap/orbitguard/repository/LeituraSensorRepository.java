package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.LeituraSensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeituraSensorRepository extends JpaRepository<LeituraSensor, Long> {

    List<LeituraSensor> findBySensorId(Long sensorId);
}