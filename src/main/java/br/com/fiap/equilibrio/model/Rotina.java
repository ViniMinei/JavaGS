package br.com.fiap.equilibrio.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "rotinas")
public class Rotina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private LocalTime horaInicioExpediente;

    private LocalTime horaFimExpediente;

    private LocalTime intervaloAlmocoInicio;

    private LocalTime intervaloAlmocoFim;

    private Integer tempoMaximoSentado; // em minutos

    private LocalDateTime dataCadastro;

    public Rotina() {
        this.dataCadastro = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public LocalTime getHoraInicioExpediente() {
        return horaInicioExpediente;
    }

    public void setHoraInicioExpediente(LocalTime horaInicioExpediente) {
        this.horaInicioExpediente = horaInicioExpediente;
    }

    public LocalTime getHoraFimExpediente() {
        return horaFimExpediente;
    }

    public void setHoraFimExpediente(LocalTime horaFimExpediente) {
        this.horaFimExpediente = horaFimExpediente;
    }

    public LocalTime getIntervaloAlmocoInicio() {
        return intervaloAlmocoInicio;
    }

    public void setIntervaloAlmocoInicio(LocalTime intervaloAlmocoInicio) {
        this.intervaloAlmocoInicio = intervaloAlmocoInicio;
    }

    public LocalTime getIntervaloAlmocoFim() {
        return intervaloAlmocoFim;
    }

    public void setIntervaloAlmocoFim(LocalTime intervaloAlmocoFim) {
        this.intervaloAlmocoFim = intervaloAlmocoFim;
    }

    public Integer getTempoMaximoSentado() {
        return tempoMaximoSentado;
    }

    public void setTempoMaximoSentado(Integer tempoMaximoSentado) {
        this.tempoMaximoSentado = tempoMaximoSentado;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
