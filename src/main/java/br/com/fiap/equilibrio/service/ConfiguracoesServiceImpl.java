package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.bo.ConfiguracoesBO;
import br.com.fiap.equilibrio.model.Configuracoes;
import org.springframework.stereotype.Service;

@Service
public class ConfiguracoesServiceImpl implements ConfiguracoesService {

    private final ConfiguracoesBO configuracoesBO;

    public ConfiguracoesServiceImpl(ConfiguracoesBO configuracoesBO) {
        this.configuracoesBO = configuracoesBO;
    }

    @Override
    public Configuracoes criarOuAtualizar(Long usuarioId, Configuracoes cfg) {
        return configuracoesBO.criarOuAtualizar(usuarioId, cfg);
    }

    @Override
    public Configuracoes buscarPorUsuario(Long usuarioId) {
        return configuracoesBO.buscarPorUsuario(usuarioId);
    }

    @Override
    public Configuracoes atualizarPorId(Long id, Configuracoes cfg) {
        return configuracoesBO.atualizarPorId(id, cfg);
    }

    @Override
    public void deletarPorId(Long id) {
        configuracoesBO.deletarPorId(id);
    }
}
