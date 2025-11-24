package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.model.Usuario;

import java.util.List;

public interface UsuarioService {
    Usuario criarUsuario(Usuario usuario);
    List<Usuario> listarUsuarios();
    Usuario buscarPorId(Long id);
    Usuario atualizarUsuario(Long id, Usuario usuario);
    void deletarUsuario(Long id);
}
