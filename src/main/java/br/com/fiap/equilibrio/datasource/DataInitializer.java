package br.com.fiap.equilibrio.datasource;

import br.com.fiap.equilibrio.dao.ConfiguracoesDAO;
import br.com.fiap.equilibrio.dao.NotificacaoDAO;
import br.com.fiap.equilibrio.dao.RotinaDAO;
import br.com.fiap.equilibrio.dao.UsuarioDAO;
import br.com.fiap.equilibrio.model.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioDAO usuarioDAO;
    private final RotinaDAO rotinaDAO;
    private final NotificacaoDAO notificacaoDAO;
    private final ConfiguracoesDAO configuracoesDAO;

    public DataInitializer(UsuarioDAO usuarioDAO, RotinaDAO rotinaDAO, NotificacaoDAO notificacaoDAO, ConfiguracoesDAO configuracoesDAO) {
        this.usuarioDAO = usuarioDAO;
        this.rotinaDAO = rotinaDAO;
        this.notificacaoDAO = notificacaoDAO;
        this.configuracoesDAO = configuracoesDAO;
    }

    @Override
    public void run(String... args) throws Exception {
        if (usuarioDAO.count() > 0) return; // already initialized

        Usuario u = new Usuario();
        u.setNome("Usuário Exemplo");
        u.setEmail("exemplo@fiap.com");
        u.setSenha("senha123");
        u.setCargo("Desenvolvedor");
        u.setJornadaTipo(JornadaTipo.PRESENCIAL);
        u.setDataCriacao(LocalDateTime.now());
        usuarioDAO.save(u);

        Rotina r = new Rotina();
        r.setUsuario(u);
        r.setHoraInicioExpediente(LocalTime.of(9,0));
        r.setHoraFimExpediente(LocalTime.of(18,0));
        r.setIntervaloAlmocoInicio(LocalTime.of(12,0));
        r.setIntervaloAlmocoFim(LocalTime.of(13,0));
        r.setTempoMaximoSentado(60);
        r.setDataCadastro(LocalDateTime.now());
        rotinaDAO.save(r);

        Notificacao n = new Notificacao();
        n.setUsuario(u);
        n.setTipo(TipoNotificacao.PAUSA);
        n.setHorarioDisparo(LocalDateTime.now().plusHours(1));
        n.setMensagem("Hora de levantar e alongar-se");
        n.setStatus(StatusNotificacao.PENDENTE);
        notificacaoDAO.save(n);

        Configuracoes cfg = new Configuracoes();
        cfg.setUsuario(u);
        cfg.setNotificacoesAtivas(true);
        cfg.setSomAtivado(true);
        cfg.setNotificacaoAlmoco(true);
        cfg.setNotificacaoPausa(true);
        cfg.setNotificacaoErgonomia(true);
        cfg.setIdioma("pt_BR");
        cfg.setTema("claro");
        configuracoesDAO.save(cfg);
    }
}
