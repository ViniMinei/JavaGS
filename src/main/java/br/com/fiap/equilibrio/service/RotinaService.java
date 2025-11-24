package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.model.Rotina;

import java.util.List;

public interface RotinaService {
    Rotina criarRotina(Rotina rotina);
    List<Rotina> listarTodas();
    List<Rotina> listarPorUsuario(Long usuarioId);
    Rotina buscarPorId(Long id);
    Rotina atualizarRotina(Long id, Rotina rotina);
    void deletarRotina(Long id);
}
