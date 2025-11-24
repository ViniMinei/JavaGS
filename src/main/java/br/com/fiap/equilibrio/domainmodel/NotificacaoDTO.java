package br.com.fiap.equilibrio.domainmodel;

import br.com.fiap.equilibrio.model.Notificacao;
import br.com.fiap.equilibrio.model.StatusNotificacao;
import br.com.fiap.equilibrio.model.TipoNotificacao;

import java.time.LocalDateTime;

public class NotificacaoDTO {

    private Long id;
    private Long usuarioId;
    private TipoNotificacao tipo;
    private LocalDateTime horarioDisparo;
    private String mensagem;
    private StatusNotificacao status;

    public NotificacaoDTO() {}

    public NotificacaoDTO(Notificacao n) {
        if (n == null) return;
        this.id = n.getId();
        this.usuarioId = n.getUsuario() != null ? n.getUsuario().getId() : null;
        this.tipo = n.getTipo();
        this.horarioDisparo = n.getHorarioDisparo();
        this.mensagem = n.getMensagem();
        this.status = n.getStatus();
    }

    public Notificacao toEntity() {
        Notificacao n = new Notificacao();
        n.setId(this.id);
        n.setTipo(this.tipo);
        n.setHorarioDisparo(this.horarioDisparo);
        n.setMensagem(this.mensagem);
        n.setStatus(this.status == null ? StatusNotificacao.PENDENTE : this.status);
        return n;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public TipoNotificacao getTipo() { return tipo; }
    public void setTipo(TipoNotificacao tipo) { this.tipo = tipo; }
    public LocalDateTime getHorarioDisparo() { return horarioDisparo; }
    public void setHorarioDisparo(LocalDateTime horarioDisparo) { this.horarioDisparo = horarioDisparo; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public StatusNotificacao getStatus() { return status; }
    public void setStatus(StatusNotificacao status) { this.status = status; }
    // no dataCriacao field for NotificacaoDTO
}
