package br.com.fiap.equilibrio.controller;

import br.com.fiap.equilibrio.service.ConfiguracoesService;
import br.com.fiap.equilibrio.model.Configuracoes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ui/configuracoes")
public class ConfiguracoesController {

    private final ConfiguracoesService configuracoesService;

    public ConfiguracoesController(ConfiguracoesService configuracoesService) {
        this.configuracoesService = configuracoesService;
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("configuracoes OK");
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Configuracoes> buscarPorUsuario(@PathVariable Long usuarioId) {
        Configuracoes cfg = configuracoesService.buscarPorUsuario(usuarioId);
        if (cfg == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(cfg);
    }
}
