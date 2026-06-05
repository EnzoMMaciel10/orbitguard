package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.Abrigo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AbrigoRepository extends JpaRepository<Abrigo, Long> {

    List<Abrigo> findByRegiaoMonitoradaId(Long regiaoId);

    List<Abrigo> findByAtivoTrue();

    List<Abrigo> findByVagasDisponiveisGreaterThan(Integer quantidade);
}