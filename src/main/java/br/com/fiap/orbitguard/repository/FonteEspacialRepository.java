package br.com.fiap.orbitguard.repository;

import br.com.fiap.orbitguard.entity.FonteEspacial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FonteEspacialRepository extends JpaRepository<FonteEspacial, Long> {

    List<FonteEspacial> findByAtivaTrue();
}