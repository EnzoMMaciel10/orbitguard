package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.RecursoAbrigo;
import br.com.fiap.orbitguard.enums.TipoRecurso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecursoAbrigoRepository extends JpaRepository<RecursoAbrigo, Long> {

    List<RecursoAbrigo> findByAbrigoId(Long abrigoId);

    List<RecursoAbrigo> findByTipoRecurso(TipoRecurso tipoRecurso);
}