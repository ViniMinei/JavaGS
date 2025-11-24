package br.com.fiap.equilibrio.controller;

import br.com.fiap.equilibrio.model.Configuracoes;
import br.com.fiap.equilibrio.model.Notificacao;
import br.com.fiap.equilibrio.model.Rotina;
import br.com.fiap.equilibrio.model.Usuario;
import br.com.fiap.equilibrio.service.ConfiguracoesService;
import br.com.fiap.equilibrio.service.NotificacaoService;
import br.com.fiap.equilibrio.service.RotinaService;
import br.com.fiap.equilibrio.service.UsuarioService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Controller
@RequestMapping("/app")
public class TemplateController {

    private final UsuarioService usuarioService;
    private final RotinaService rotinaService;
    private final NotificacaoService notificacaoService;
    private final ConfiguracoesService configuracoesService;

    public TemplateController(UsuarioService usuarioService, RotinaService rotinaService, NotificacaoService notificacaoService, ConfiguracoesService configuracoesService) {
        this.usuarioService = usuarioService;
        this.rotinaService = rotinaService;
        this.notificacaoService = notificacaoService;
        this.configuracoesService = configuracoesService;
    }

    @GetMapping
    public String index() {
        return "index";
    }

    // Usuarios
    @GetMapping("/usuarios")
    public String usuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        model.addAttribute("usuarioForm", new Usuario());
        return "usuarios";
    }

    @PostMapping("/usuarios")
    public String criarUsuario(@ModelAttribute("usuarioForm") Usuario usuario, RedirectAttributes ra) {
        try {
            usuario.setDataCriacao(LocalDateTime.now());
            usuarioService.criarUsuario(usuario);
            ra.addFlashAttribute("successMessage", "Usuário criado com sucesso.");
        } catch (br.com.fiap.equilibrio.util.BusinessException ex) {
            ra.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/app/usuarios";
    }

    // Rotinas
    @GetMapping("/rotinas")
    public String rotinas(Model model) {
        model.addAttribute("rotinas", rotinaService.listarTodas());
        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        model.addAttribute("rotinaForm", new Rotina());
        return "rotinas";
    }

    @PostMapping("/rotinas")
    public String criarRotina(@ModelAttribute("rotinaForm") Rotina rotina, RedirectAttributes ra) {
        try {
            rotina.setDataCadastro(LocalDateTime.now());
            rotinaService.criarRotina(rotina);
            ra.addFlashAttribute("successMessage", "Rotina criada com sucesso.");
        } catch (br.com.fiap.equilibrio.util.BusinessException ex) {
            ra.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/app/rotinas";
    }

    // Notificacoes
    @GetMapping("/notificacoes")
    public String notificacoes(Model model) {
        model.addAttribute("notificacoes", notificacaoService.listarTodas());
        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        model.addAttribute("notificacaoForm", new Notificacao());
        return "notificacoes";
    }

    @PostMapping("/notificacoes")
    public String criarNotificacao(@ModelAttribute("notificacaoForm") Notificacao notificacao, RedirectAttributes ra) {
        try {
            notificacaoService.criarNotificacao(notificacao);
            ra.addFlashAttribute("successMessage", "Notificação criada com sucesso.");
        } catch (br.com.fiap.equilibrio.util.BusinessException ex) {
            ra.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/app/notificacoes";
    }

    // Configuracoes
    @GetMapping("/configuracoes")
    public String configuracoes(Model model) {
        model.addAttribute("usuarios", usuarioService.listarUsuarios());
        model.addAttribute("configuracoesForm", new Configuracoes());
        return "configuracoes";
    }

    @PostMapping("/configuracoes")
    public String criarConfiguracoes(@ModelAttribute("configuracoesForm") Configuracoes cfg, RedirectAttributes ra) {
        try {
            configuracoesService.criarOuAtualizar(cfg.getUsuario() != null ? cfg.getUsuario().getId() : null, cfg);
            ra.addFlashAttribute("successMessage", "Configurações salvas com sucesso.");
        } catch (br.com.fiap.equilibrio.util.BusinessException ex) {
            ra.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/app/configuracoes";
    }
}
