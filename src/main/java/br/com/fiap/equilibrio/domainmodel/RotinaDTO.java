package br.com.fiap.equilibrio.domainmodel;

import br.com.fiap.equilibrio.model.Rotina;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class RotinaDTO {

    private Long id;
    private Long usuarioId;
    private LocalTime horaInicioExpediente;
    private LocalTime horaFimExpediente;
    private LocalTime intervaloAlmocoInicio;
    private LocalTime intervaloAlmocoFim;
    private Integer tempoMaximoSentado;
    private LocalDateTime dataCadastro;

    public RotinaDTO() {}

    public RotinaDTO(Rotina r) {
        if (r == null) return;
        this.id = r.getId();
        this.usuarioId = r.getUsuario() != null ? r.getUsuario().getId() : null;
        this.horaInicioExpediente = r.getHoraInicioExpediente();
        this.horaFimExpediente = r.getHoraFimExpediente();
        this.intervaloAlmocoInicio = r.getIntervaloAlmocoInicio();
        this.intervaloAlmocoFim = r.getIntervaloAlmocoFim();
        this.tempoMaximoSentado = r.getTempoMaximoSentado();
        this.dataCadastro = r.getDataCadastro();
    }

    public Rotina toEntity() {
        Rotina r = new Rotina();
        r.setId(this.id);
        r.setHoraInicioExpediente(this.horaInicioExpediente);
        r.setHoraFimExpediente(this.horaFimExpediente);
        r.setIntervaloAlmocoInicio(this.intervaloAlmocoInicio);
        r.setIntervaloAlmocoFim(this.intervaloAlmocoFim);
        r.setTempoMaximoSentado(this.tempoMaximoSentado);
        r.setDataCadastro(this.dataCadastro);
        return r;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public LocalTime getHoraInicioExpediente() { return horaInicioExpediente; }
    public void setHoraInicioExpediente(LocalTime horaInicioExpediente) { this.horaInicioExpediente = horaInicioExpediente; }
    public LocalTime getHoraFimExpediente() { return horaFimExpediente; }
    public void setHoraFimExpediente(LocalTime horaFimExpediente) { this.horaFimExpediente = horaFimExpediente; }
    public LocalTime getIntervaloAlmocoInicio() { return intervaloAlmocoInicio; }
    public void setIntervaloAlmocoInicio(LocalTime intervaloAlmocoInicio) { this.intervaloAlmocoInicio = intervaloAlmocoInicio; }
    public LocalTime getIntervaloAlmocoFim() { return intervaloAlmocoFim; }
    public void setIntervaloAlmocoFim(LocalTime intervaloAlmocoFim) { this.intervaloAlmocoFim = intervaloAlmocoFim; }
    public Integer getTempoMaximoSentado() { return tempoMaximoSentado; }
    public void setTempoMaximoSentado(Integer tempoMaximoSentado) { this.tempoMaximoSentado = tempoMaximoSentado; }
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
}
