package br.com.fiap.equilibrio.bo;

import br.com.fiap.equilibrio.dao.ConfiguracoesDAO;
import br.com.fiap.equilibrio.dao.UsuarioDAO;
import br.com.fiap.equilibrio.model.Configuracoes;
import br.com.fiap.equilibrio.model.Usuario;
import br.com.fiap.equilibrio.util.BusinessException;
import org.springframework.stereotype.Service;

@Service
public class ConfiguracoesBO {

    private final ConfiguracoesDAO configuracoesDAO;
    private final UsuarioDAO usuarioDAO;

    public ConfiguracoesBO(ConfiguracoesDAO configuracoesDAO, UsuarioDAO usuarioDAO) {
        this.configuracoesDAO = configuracoesDAO;
        this.usuarioDAO = usuarioDAO;
    }

    public Configuracoes criarOuAtualizar(Long usuarioId, Configuracoes cfg) {
        Usuario u = usuarioDAO.findById(usuarioId).orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        // Se notificacoes ativadas, pelo menos uma das notificacoes específicas deve estar ativa
        if (cfg.getNotificacoesAtivas() != null && cfg.getNotificacoesAtivas()) {
            boolean any = Boolean.TRUE.equals(cfg.getNotificacaoAlmoco()) || Boolean.TRUE.equals(cfg.getNotificacaoPausa()) || Boolean.TRUE.equals(cfg.getNotificacaoErgonomia());
            if (!any) {
                throw new BusinessException("Pelo menos uma notificação específica deve estar ativa se notificações gerais estiverem ativas");
            }
        }

        Configuracoes existing = configuracoesDAO.findByUsuarioId(usuarioId);
        if (existing == null) {
            cfg.setUsuario(u);
            return configuracoesDAO.save(cfg);
        }
        existing.setNotificacoesAtivas(cfg.getNotificacoesAtivas());
        existing.setSomAtivado(cfg.getSomAtivado());
        existing.setNotificacaoAlmoco(cfg.getNotificacaoAlmoco());
        existing.setNotificacaoPausa(cfg.getNotificacaoPausa());
        existing.setNotificacaoErgonomia(cfg.getNotificacaoErgonomia());
        existing.setIdioma(cfg.getIdioma());
        existing.setTema(cfg.getTema());
        return configuracoesDAO.save(existing);
    }

    public Configuracoes buscarPorUsuario(Long usuarioId) {
        return configuracoesDAO.findByUsuarioId(usuarioId);
    }

    public Configuracoes atualizarPorId(Long id, Configuracoes update) {
        Configuracoes existing = configuracoesDAO.findById(id).orElseThrow(() -> new BusinessException("Configurações não encontradas"));

        if (update.getNotificacoesAtivas() != null && update.getNotificacoesAtivas()) {
            boolean any = Boolean.TRUE.equals(update.getNotificacaoAlmoco()) || Boolean.TRUE.equals(update.getNotificacaoPausa()) || Boolean.TRUE.equals(update.getNotificacaoErgonomia());
            if (!any) {
                throw new BusinessException("Pelo menos uma notificação específica deve estar ativa se notificações gerais estiverem ativas");
            }
        }

        existing.setNotificacoesAtivas(update.getNotificacoesAtivas());
        existing.setSomAtivado(update.getSomAtivado());
        existing.setNotificacaoAlmoco(update.getNotificacaoAlmoco());
        existing.setNotificacaoPausa(update.getNotificacaoPausa());
        existing.setNotificacaoErgonomia(update.getNotificacaoErgonomia());
        existing.setIdioma(update.getIdioma());
        existing.setTema(update.getTema());

        return configuracoesDAO.save(existing);
    }

    public void deletarPorId(Long id) {
        Configuracoes existing = configuracoesDAO.findById(id).orElseThrow(() -> new BusinessException("Configurações não encontradas"));
        configuracoesDAO.delete(existing);
    }
}
