package br.com.fiap.equilibrio.model;

import jakarta.persistence.*;

@Entity
@Table(name = "configuracoes")
public class Configuracoes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", unique = true, nullable = false)
    private Usuario usuario;

    private Boolean notificacoesAtivas = true;

    private Boolean somAtivado = true;

    private Boolean notificacaoAlmoco = true;

    private Boolean notificacaoPausa = true;

    private Boolean notificacaoErgonomia = true;

    private String idioma = "pt_BR";

    private String tema = "claro";

    public Configuracoes() {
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

    public Boolean getNotificacoesAtivas() {
        return notificacoesAtivas;
    }

    public void setNotificacoesAtivas(Boolean notificacoesAtivas) {
        this.notificacoesAtivas = notificacoesAtivas;
    }

    public Boolean getSomAtivado() {
        return somAtivado;
    }

    public void setSomAtivado(Boolean somAtivado) {
        this.somAtivado = somAtivado;
    }

    public Boolean getNotificacaoAlmoco() {
        return notificacaoAlmoco;
    }

    public void setNotificacaoAlmoco(Boolean notificacaoAlmoco) {
        this.notificacaoAlmoco = notificacaoAlmoco;
    }

    public Boolean getNotificacaoPausa() {
        return notificacaoPausa;
    }

    public void setNotificacaoPausa(Boolean notificacaoPausa) {
        this.notificacaoPausa = notificacaoPausa;
    }

    public Boolean getNotificacaoErgonomia() {
        return notificacaoErgonomia;
    }

    public void setNotificacaoErgonomia(Boolean notificacaoErgonomia) {
        this.notificacaoErgonomia = notificacaoErgonomia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
}
