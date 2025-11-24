package br.com.fiap.equilibrio.service;

import br.com.fiap.equilibrio.bo.RotinaBO;
import br.com.fiap.equilibrio.model.Rotina;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RotinaServiceImpl implements RotinaService {

    private final RotinaBO rotinaBO;

    public RotinaServiceImpl(RotinaBO rotinaBO) {
        this.rotinaBO = rotinaBO;
    }

    @Override
    public Rotina criarRotina(Rotina rotina) {
        return rotinaBO.criarRotina(rotina);
    }

    @Override
    public List<Rotina> listarTodas() {
        return rotinaBO.listarTodas();
    }

    @Override
    public List<Rotina> listarPorUsuario(Long usuarioId) {
        return rotinaBO.listarPorUsuario(usuarioId);
    }

    @Override
    public Rotina buscarPorId(Long id) {
        return rotinaBO.buscarPorId(id);
    }

    @Override
    public Rotina atualizarRotina(Long id, Rotina rotina) {
        return rotinaBO.atualizarRotina(id, rotina);
    }

    @Override
    public void deletarRotina(Long id) {
        rotinaBO.deletarRotina(id);
    }
}
