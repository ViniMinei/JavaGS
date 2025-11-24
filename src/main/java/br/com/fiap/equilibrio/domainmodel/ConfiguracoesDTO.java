package br.com.fiap.equilibrio.domainmodel;

import br.com.fiap.equilibrio.model.Configuracoes;

public class ConfiguracoesDTO {

    private Long id;
    private Long usuarioId;
    private Boolean notificacoesAtivas;
    private Boolean somAtivado;
    private Boolean notificacaoAlmoco;
    private Boolean notificacaoPausa;
    private Boolean notificacaoErgonomia;
    private String idioma;
    private String tema;

    public ConfiguracoesDTO() {}

    public ConfiguracoesDTO(Configuracoes c) {
        if (c == null) return;
        this.id = c.getId();
        this.usuarioId = c.getUsuario() != null ? c.getUsuario().getId() : null;
        this.notificacoesAtivas = c.getNotificacoesAtivas();
        this.somAtivado = c.getSomAtivado();
        this.notificacaoAlmoco = c.getNotificacaoAlmoco();
        this.notificacaoPausa = c.getNotificacaoPausa();
        this.notificacaoErgonomia = c.getNotificacaoErgonomia();
        this.idioma = c.getIdioma();
        this.tema = c.getTema();
    }

    public Configuracoes toEntity() {
        Configuracoes c = new Configuracoes();
        c.setId(this.id);
        c.setNotificacoesAtivas(this.notificacoesAtivas);
        c.setSomAtivado(this.somAtivado);
        c.setNotificacaoAlmoco(this.notificacaoAlmoco);
        c.setNotificacaoPausa(this.notificacaoPausa);
        c.setNotificacaoErgonomia(this.notificacaoErgonomia);
        c.setIdioma(this.idioma);
        c.setTema(this.tema);
        return c;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    public Boolean getNotificacoesAtivas() { return notificacoesAtivas; }
    public void setNotificacoesAtivas(Boolean notificacoesAtivas) { this.notificacoesAtivas = notificacoesAtivas; }
    public Boolean getSomAtivado() { return somAtivado; }
    public void setSomAtivado(Boolean somAtivado) { this.somAtivado = somAtivado; }
    public Boolean getNotificacaoAlmoco() { return notificacaoAlmoco; }
    public void setNotificacaoAlmoco(Boolean notificacaoAlmoco) { this.notificacaoAlmoco = notificacaoAlmoco; }
    public Boolean getNotificacaoPausa() { return notificacaoPausa; }
    public void setNotificacaoPausa(Boolean notificacaoPausa) { this.notificacaoPausa = notificacaoPausa; }
    public Boolean getNotificacaoErgonomia() { return notificacaoErgonomia; }
    public void setNotificacaoErgonomia(Boolean notificacaoErgonomia) { this.notificacaoErgonomia = notificacaoErgonomia; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
}
