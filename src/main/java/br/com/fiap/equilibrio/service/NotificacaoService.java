package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.model.Notificacao;

import java.util.List;

public interface NotificacaoService {
    Notificacao criarNotificacao(Notificacao n);
    List<Notificacao> listarTodas();
    List<Notificacao> listarPorUsuario(Long usuarioId);
    Notificacao buscarPorId(Long id);
    Notificacao atualizarNotificacao(Long id, Notificacao n);
    void marcarComoLida(Long id);
    void deletarNotificacao(Long id);
}
