package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.bo.NotificacaoBO;
import br.com.fiap.equilibrio.model.Notificacao;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificacaoServiceImpl implements NotificacaoService {

    private final NotificacaoBO notificacaoBO;

    public NotificacaoServiceImpl(NotificacaoBO notificacaoBO) {
        this.notificacaoBO = notificacaoBO;
    }

    @Override
    public Notificacao criarNotificacao(Notificacao n) {
        return notificacaoBO.criarNotificacao(n);
    }

    @Override
    public List<Notificacao> listarTodas() {
        return notificacaoBO.listarTodas();
    }

    @Override
    public List<Notificacao> listarPorUsuario(Long usuarioId) {
        return notificacaoBO.listarPorUsuario(usuarioId);
    }

    @Override
    public Notificacao buscarPorId(Long id) {
        return notificacaoBO.buscarPorId(id);
    }

    @Override
    public Notificacao atualizarNotificacao(Long id, Notificacao n) {
        return notificacaoBO.atualizarNotificacao(id, n);
    }

    @Override
    public void marcarComoLida(Long id) {
        notificacaoBO.marcarComoLida(id);
    }

    @Override
    public void deletarNotificacao(Long id) {
        notificacaoBO.deletarNotificacao(id);
    }
}
