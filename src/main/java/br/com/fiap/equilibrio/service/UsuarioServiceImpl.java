package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.bo.UsuarioBO;
import br.com.fiap.equilibrio.model.Usuario;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioBO usuarioBO;

    public UsuarioServiceImpl(UsuarioBO usuarioBO) {
        this.usuarioBO = usuarioBO;
    }

    @Override
    public Usuario criarUsuario(Usuario usuario) {
        return usuarioBO.criarUsuario(usuario);
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioBO.listarUsuarios();
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return usuarioBO.buscarPorId(id);
    }

    @Override
    public Usuario atualizarUsuario(Long id, Usuario usuario) {
        return usuarioBO.atualizarUsuario(id, usuario);
    }

    @Override
    public void deletarUsuario(Long id) {
        usuarioBO.deletarUsuario(id);
    }
}
