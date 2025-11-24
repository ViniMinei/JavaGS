package br.com.fiap.equilibrio.domainmodel;

import br.com.fiap.equilibrio.model.JornadaTipo;
import br.com.fiap.equilibrio.model.Usuario;

import java.time.LocalDateTime;

public class UsuarioDTO {

    private Long id;
    private String nome;
    private String email;
    private String cargo;
    private JornadaTipo jornadaTipo;
    private LocalDateTime dataCriacao;

    public UsuarioDTO() {}

    public UsuarioDTO(Usuario u) {
        if (u == null) return;
        this.id = u.getId();
        this.nome = u.getNome();
        this.email = u.getEmail();
        this.cargo = u.getCargo();
        this.jornadaTipo = u.getJornadaTipo();
        this.dataCriacao = u.getDataCriacao();
    }

    public Usuario toEntity() {
        Usuario u = new Usuario();
        u.setId(this.id);
        u.setNome(this.nome);
        u.setEmail(this.email);
        u.setCargo(this.cargo);
        u.setJornadaTipo(this.jornadaTipo);
        u.setDataCriacao(this.dataCriacao);
        return u;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public JornadaTipo getJornadaTipo() { return jornadaTipo; }
    public void setJornadaTipo(JornadaTipo jornadaTipo) { this.jornadaTipo = jornadaTipo; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}
