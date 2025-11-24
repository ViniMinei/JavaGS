package br.com.fiap.equilibrio.resource;

import br.com.fiap.equilibrio.service.RotinaService;
import br.com.fiap.equilibrio.model.Rotina;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rotinas")
public class RotinaResource {

    private final RotinaService rotinaService;

    public RotinaResource(RotinaService rotinaService) {
        this.rotinaService = rotinaService;
    }

    @PostMapping
    public ResponseEntity<Rotina> criar(@RequestBody Rotina rotina) {
        Rotina created = rotinaService.criarRotina(rotina);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Rotina> listar() {
        return rotinaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rotina> buscar(@PathVariable Long id) {
        Rotina r = rotinaService.buscarPorId(id);
        if (r == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(r);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Rotina> listarPorUsuario(@PathVariable Long usuarioId) {
        return rotinaService.listarPorUsuario(usuarioId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rotina> atualizar(@PathVariable Long id, @RequestBody Rotina rotina) {
        Rotina updated = rotinaService.atualizarRotina(id, rotina);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        rotinaService.deletarRotina(id);
        return ResponseEntity.noContent().build();
    }
}
