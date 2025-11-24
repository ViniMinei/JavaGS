package br.com.fiap.equilibrio.dao;

import br.com.fiap.equilibrio.model.Rotina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RotinaDAO extends JpaRepository<Rotina, Long> {
    List<Rotina> findByUsuarioId(Long usuarioId);
}
