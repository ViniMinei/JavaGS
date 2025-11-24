package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.model.Configuracoes;

public interface ConfiguracoesService {
    Configuracoes criarOuAtualizar(Long usuarioId, Configuracoes cfg);
    Configuracoes buscarPorUsuario(Long usuarioId);
    Configuracoes atualizarPorId(Long id, Configuracoes cfg);
    void deletarPorId(Long id);
}
