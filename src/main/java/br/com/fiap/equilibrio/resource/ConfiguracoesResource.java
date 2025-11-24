package br.com.fiap.equilibrio.resource;

import br.com.fiap.equilibrio.service.ConfiguracoesService;
import br.com.fiap.equilibrio.model.Configuracoes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/configuracoes")
public class ConfiguracoesResource {

    private final ConfiguracoesService configuracoesService;

    public ConfiguracoesResource(ConfiguracoesService configuracoesService) {
        this.configuracoesService = configuracoesService;
    }

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<Configuracoes> criarOuAtualizar(@PathVariable Long usuarioId, @RequestBody Configuracoes cfg) {
        Configuracoes saved = configuracoesService.criarOuAtualizar(usuarioId, cfg);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<Configuracoes> buscarPorUsuario(@PathVariable Long usuarioId) {
        Configuracoes cfg = configuracoesService.buscarPorUsuario(usuarioId);
        if (cfg == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(cfg);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Configuracoes> atualizarPorId(@PathVariable Long id, @RequestBody Configuracoes cfg) {
        Configuracoes updated = configuracoesService.atualizarPorId(id, cfg);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPorId(@PathVariable Long id) {
        configuracoesService.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }
}
