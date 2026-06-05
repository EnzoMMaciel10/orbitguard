package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.HistoricoRisco;
import br.com.fiap.orbitguard.entity.HistoricoRiscoId;
import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.TipoRisco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface HistoricoRiscoRepository extends JpaRepository<HistoricoRisco, HistoricoRiscoId> {

    @Query("SELECT h FROM HistoricoRisco h WHERE h.regiaoMonitorada.id = :regiaoId")
    List<HistoricoRisco> buscarPorRegiaoId(@Param("regiaoId") Long regiaoId);

    @Query("SELECT h FROM HistoricoRisco h WHERE h.tipoRisco = :tipoRisco")
    List<HistoricoRisco> buscarPorTipoRisco(@Param("tipoRisco") TipoRisco tipoRisco);

    @Query("SELECT h FROM HistoricoRisco h WHERE h.nivelRisco = :nivelRisco")
    List<HistoricoRisco> buscarPorNivelRisco(@Param("nivelRisco") NivelRisco nivelRisco);
}