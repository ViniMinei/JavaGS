package br.com.fiap.equilibrio.dao;

import br.com.fiap.equilibrio.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioDAO extends JpaRepository<Usuario, Long> {
    Usuario findByEmail(String email);
}
