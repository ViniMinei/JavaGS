package br.com.fiap.equilibrio.controller;

import br.com.fiap.equilibrio.service.RotinaService;
import br.com.fiap.equilibrio.model.Rotina;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/ui/rotinas")
public class RotinaController {

    private final RotinaService rotinaService;

    public RotinaController(RotinaService rotinaService) {
        this.rotinaService = rotinaService;
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("rotinas OK");
    }

    @GetMapping
    public List<Rotina> listarTodas() {
        return rotinaService.listarTodas();
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Rotina> listarPorUsuario(@PathVariable Long usuarioId) {
        return rotinaService.listarPorUsuario(usuarioId);
    }
}
