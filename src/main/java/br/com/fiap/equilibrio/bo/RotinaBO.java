package br.com.fiap.equilibrio.bo;

import br.com.fiap.equilibrio.dao.RotinaDAO;
import br.com.fiap.equilibrio.dao.UsuarioDAO;
import br.com.fiap.equilibrio.model.Rotina;
import br.com.fiap.equilibrio.model.Usuario;
import br.com.fiap.equilibrio.util.BusinessException;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class RotinaBO {

    private final RotinaDAO rotinaDAO;
    private final UsuarioDAO usuarioDAO;

    public RotinaBO(RotinaDAO rotinaDAO, UsuarioDAO usuarioDAO) {
        this.rotinaDAO = rotinaDAO;
        this.usuarioDAO = usuarioDAO;
    }

    public Rotina criarRotina(Rotina rotina) {
        if (rotina.getUsuario() == null || rotina.getUsuario().getId() == null) {
            throw new BusinessException("Rotina deve estar associada a um usuário");
        }
        Usuario u = usuarioDAO.findById(rotina.getUsuario().getId()).orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        LocalTime inicio = rotina.getHoraInicioExpediente();
        LocalTime fim = rotina.getHoraFimExpediente();
        if (inicio == null || fim == null || !inicio.isBefore(fim)) {
            throw new BusinessException("horaInicioExpediente deve ser anterior a horaFimExpediente");
        }

        if (rotina.getIntervaloAlmocoInicio() != null && rotina.getIntervaloAlmocoFim() != null) {
            if (!(rotina.getIntervaloAlmocoInicio().isAfter(inicio) || rotina.getIntervaloAlmocoInicio().equals(inicio)) || !(rotina.getIntervaloAlmocoFim().isBefore(fim) || rotina.getIntervaloAlmocoFim().equals(fim))) {
                throw new BusinessException("Intervalo de almoço deve estar dentro do expediente");
            }
        }

        if (rotina.getTempoMaximoSentado() != null && rotina.getTempoMaximoSentado() < 30) {
            throw new BusinessException("tempoMaximoSentado deve ser ao menos 30 minutos");
        }

        // impedir duplicidade simples: mesmo usuário com mesmo horário inicio/fim
        List<Rotina> existentes = rotinaDAO.findByUsuarioId(u.getId());
        for (Rotina r : existentes) {
            if (r.getHoraInicioExpediente() != null && r.getHoraFimExpediente() != null && r.getHoraInicioExpediente().equals(inicio) && r.getHoraFimExpediente().equals(fim)) {
                throw new BusinessException("Rotina já cadastrada com os mesmos horários para este usuário");
            }
        }

        return rotinaDAO.save(rotina);
    }

    public List<Rotina> listarPorUsuario(Long usuarioId) {
        return rotinaDAO.findByUsuarioId(usuarioId);
    }

    public List<Rotina> listarTodas() {
        return rotinaDAO.findAll();
    }

    public Rotina buscarPorId(Long id) {
        return rotinaDAO.findById(id).orElse(null);
    }

    public Rotina atualizarRotina(Long id, Rotina update) {
        Rotina existing = rotinaDAO.findById(id).orElseThrow(() -> new BusinessException("Rotina não encontrada"));

        if (update.getHoraInicioExpediente() == null || update.getHoraFimExpediente() == null || !update.getHoraInicioExpediente().isBefore(update.getHoraFimExpediente())) {
            throw new BusinessException("horaInicioExpediente deve ser anterior a horaFimExpediente");
        }

        if (update.getIntervaloAlmocoInicio() != null && update.getIntervaloAlmocoFim() != null) {
            if (!(update.getIntervaloAlmocoInicio().isAfter(update.getHoraInicioExpediente()) || update.getIntervaloAlmocoInicio().equals(update.getHoraInicioExpediente())) || !(update.getIntervaloAlmocoFim().isBefore(update.getHoraFimExpediente()) || update.getIntervaloAlmocoFim().equals(update.getHoraFimExpediente()))) {
                throw new BusinessException("Intervalo de almoço deve estar dentro do expediente");
            }
        }

        if (update.getTempoMaximoSentado() != null && update.getTempoMaximoSentado() < 30) {
            throw new BusinessException("tempoMaximoSentado deve ser ao menos 30 minutos");
        }

        existing.setHoraInicioExpediente(update.getHoraInicioExpediente());
        existing.setHoraFimExpediente(update.getHoraFimExpediente());
        existing.setIntervaloAlmocoInicio(update.getIntervaloAlmocoInicio());
        existing.setIntervaloAlmocoFim(update.getIntervaloAlmocoFim());
        existing.setTempoMaximoSentado(update.getTempoMaximoSentado());

        return rotinaDAO.save(existing);
    }

    public void deletarRotina(Long id) {
        Rotina r = rotinaDAO.findById(id).orElseThrow(() -> new BusinessException("Rotina não encontrada"));
        rotinaDAO.delete(r);
    }
}
