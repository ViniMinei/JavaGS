package br.com.fiap.equilibrio.bo;

import br.com.fiap.equilibrio.dao.ConfiguracoesDAO;
import br.com.fiap.equilibrio.dao.RotinaDAO;
import br.com.fiap.equilibrio.dao.UsuarioDAO;
import br.com.fiap.equilibrio.model.Configuracoes;
import br.com.fiap.equilibrio.model.Rotina;
import br.com.fiap.equilibrio.model.Usuario;
import br.com.fiap.equilibrio.util.BusinessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioBO {

    private final UsuarioDAO usuarioDAO;
    private final RotinaDAO rotinaDAO;
    private final ConfiguracoesDAO configuracoesDAO;

    public UsuarioBO(UsuarioDAO usuarioDAO, RotinaDAO rotinaDAO, ConfiguracoesDAO configuracoesDAO) {
        this.usuarioDAO = usuarioDAO;
        this.rotinaDAO = rotinaDAO;
        this.configuracoesDAO = configuracoesDAO;
    }

    public Usuario criarUsuario(Usuario usuario) {
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new BusinessException("Email é obrigatório");
        }
        if (usuarioDAO.findByEmail(usuario.getEmail()) != null) {
            throw new BusinessException("Email já cadastrado");
        }
        if (usuario.getSenha() == null || usuario.getSenha().length() < 6) {
            throw new BusinessException("Senha deve ter ao menos 6 caracteres");
        }

        Usuario saved = usuarioDAO.save(usuario);

        // criar configurações padrão
        Configuracoes cfg = new Configuracoes();
        cfg.setUsuario(saved);
        configuracoesDAO.save(cfg);
        saved.setConfiguracoes(cfg);

        return saved;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioDAO.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioDAO.findById(id).orElse(null);
    }

    public Usuario atualizarUsuario(Long id, Usuario update) {
        Usuario existing = usuarioDAO.findById(id).orElseThrow(() -> new BusinessException("Usuário não encontrado"));
        existing.setNome(update.getNome());
        existing.setCargo(update.getCargo());
        existing.setJornadaTipo(update.getJornadaTipo());
        // email: verificar se mudou e único
        if (update.getEmail() != null && !update.getEmail().equals(existing.getEmail())) {
            if (usuarioDAO.findByEmail(update.getEmail()) != null) {
                throw new BusinessException("Email já cadastrado por outro usuário");
            }
            existing.setEmail(update.getEmail());
        }
        return usuarioDAO.save(existing);
    }

    public void deletarUsuario(Long id) {
        Usuario u = usuarioDAO.findById(id).orElseThrow(() -> new BusinessException("Usuário não encontrado"));
        if (!rotinaDAO.findByUsuarioId(id).isEmpty()) {
            throw new BusinessException("Não é possível deletar usuário com rotinas ativas");
        }
        // remover configurações se existirem
        Configuracoes cfg = configuracoesDAO.findByUsuarioId(id);
        if (cfg != null) {
            configuracoesDAO.delete(cfg);
        }
        usuarioDAO.delete(u);
    }
}
