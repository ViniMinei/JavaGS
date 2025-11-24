package br.com.fiap.equilibrio.bo;

import br.com.fiap.equilibrio.dao.NotificacaoDAO;
import br.com.fiap.equilibrio.dao.RotinaDAO;
import br.com.fiap.equilibrio.dao.UsuarioDAO;
import br.com.fiap.equilibrio.model.Notificacao;
import br.com.fiap.equilibrio.model.Rotina;
import br.com.fiap.equilibrio.model.Usuario;
import br.com.fiap.equilibrio.util.BusinessException;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class NotificacaoBO {

    private final NotificacaoDAO notificacaoDAO;
    private final UsuarioDAO usuarioDAO;
    private final RotinaDAO rotinaDAO;

    public NotificacaoBO(NotificacaoDAO notificacaoDAO, UsuarioDAO usuarioDAO, RotinaDAO rotinaDAO) {
        this.notificacaoDAO = notificacaoDAO;
        this.usuarioDAO = usuarioDAO;
        this.rotinaDAO = rotinaDAO;
    }

    public Notificacao criarNotificacao(Notificacao n) {
        if (n.getUsuario() == null || n.getUsuario().getId() == null) {
            throw new BusinessException("Notificação deve estar associada a um usuário");
        }
        Usuario u = usuarioDAO.findById(n.getUsuario().getId()).orElseThrow(() -> new BusinessException("Usuário não encontrado"));

        // validar horário dentro do expediente do usuário
        if (n.getHorarioDisparo() == null) {
            throw new BusinessException("horarioDisparo é obrigatório");
        }
        LocalTime ht = n.getHorarioDisparo().toLocalTime();
        List<Rotina> rotinas = rotinaDAO.findByUsuarioId(u.getId());
        boolean dentro = false;
        for (Rotina r : rotinas) {
            if (r.getHoraInicioExpediente() != null && r.getHoraFimExpediente() != null) {
                if ((ht.equals(r.getHoraInicioExpediente()) || ht.isAfter(r.getHoraInicioExpediente())) && ht.isBefore(r.getHoraFimExpediente())) {
                    // opcional: checar se cai no intervalo de almoço
                    if (r.getIntervaloAlmocoInicio() != null && r.getIntervaloAlmocoFim() != null) {
                        if (ht.isAfter(r.getIntervaloAlmocoInicio()) && !ht.isAfter(r.getIntervaloAlmocoFim())) {
                            dentro = false;
                            continue;
                        }
                    }
                    dentro = true;
                    break;
                }
            }
        }
        if (!dentro) {
            throw new BusinessException("Horario de disparo fora do expediente");
        }

        return notificacaoDAO.save(n);
    }

    public List<Notificacao> listarPorUsuario(Long usuarioId) {
        return notificacaoDAO.findByUsuarioId(usuarioId);
    }

    public void marcarComoLida(Long id) {
        Notificacao n = notificacaoDAO.findById(id).orElseThrow(() -> new BusinessException("Notificação não encontrada"));
        n.setStatus(br.com.fiap.equilibrio.model.StatusNotificacao.LIDA);
        notificacaoDAO.save(n);
    }

    public List<Notificacao> listarTodas() {
        return notificacaoDAO.findAll();
    }

    public Notificacao buscarPorId(Long id) {
        return notificacaoDAO.findById(id).orElse(null);
    }

    public Notificacao atualizarNotificacao(Long id, Notificacao update) {
        Notificacao existing = notificacaoDAO.findById(id).orElseThrow(() -> new BusinessException("Notificação não encontrada"));

        if (update.getHorarioDisparo() == null) {
            throw new BusinessException("horarioDisparo é obrigatório");
        }

        // validar horário dentro do expediente do usuário
        java.time.LocalTime ht = update.getHorarioDisparo().toLocalTime();
        java.util.List<br.com.fiap.equilibrio.model.Rotina> rotinas = rotinaDAO.findByUsuarioId(existing.getUsuario().getId());
        boolean dentro = false;
        for (br.com.fiap.equilibrio.model.Rotina r : rotinas) {
            if (r.getHoraInicioExpediente() != null && r.getHoraFimExpediente() != null) {
                if ((ht.equals(r.getHoraInicioExpediente()) || ht.isAfter(r.getHoraInicioExpediente())) && ht.isBefore(r.getHoraFimExpediente())) {
                    if (r.getIntervaloAlmocoInicio() != null && r.getIntervaloAlmocoFim() != null) {
                        if (ht.isAfter(r.getIntervaloAlmocoInicio()) && !ht.isAfter(r.getIntervaloAlmocoFim())) {
                            dentro = false;
                            continue;
                        }
                    }
                    dentro = true;
                    break;
                }
            }
        }
        if (!dentro) {
            throw new BusinessException("Horario de disparo fora do expediente");
        }

        existing.setHorarioDisparo(update.getHorarioDisparo());
        existing.setMensagem(update.getMensagem());
        existing.setTipo(update.getTipo());
        existing.setStatus(update.getStatus());
        return notificacaoDAO.save(existing);
    }

    public void deletarNotificacao(Long id) {
        Notificacao n = notificacaoDAO.findById(id).orElseThrow(() -> new BusinessException("Notificação não encontrada"));
        notificacaoDAO.delete(n);
    }
}
