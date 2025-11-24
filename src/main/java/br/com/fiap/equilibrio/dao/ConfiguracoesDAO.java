package br.com.fiap.equilibrio.dao;

import br.com.fiap.equilibrio.model.Configuracoes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfiguracoesDAO extends JpaRepository<Configuracoes, Long> {
    Configuracoes findByUsuarioId(Long usuarioId);
}
