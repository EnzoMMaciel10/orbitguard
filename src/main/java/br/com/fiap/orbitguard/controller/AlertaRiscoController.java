package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.AlertaRiscoRequest;
import br.com.fiap.orbitguard.dto.response.AlertaRiscoResponse;
import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.StatusAlerta;
import br.com.fiap.orbitguard.enums.TipoRisco;
import br.com.fiap.orbitguard.service.AlertaRiscoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alertas")
public class AlertaRiscoController {

    private final AlertaRiscoService alertaRiscoService;

    public AlertaRiscoController(AlertaRiscoService alertaRiscoService) {
        this.alertaRiscoService = alertaRiscoService;
    }

    @PostMapping
    public ResponseEntity<AlertaRiscoResponse> cadastrar(@RequestBody @Valid AlertaRiscoRequest request) {
        AlertaRiscoResponse response = alertaRiscoService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AlertaRiscoResponse>> listarTodos() {
        List<AlertaRiscoResponse> alertas = alertaRiscoService.listarTodos();
        return ResponseEntity.ok(alertas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlertaRiscoResponse> buscarPorId(@PathVariable Long id) {
        AlertaRiscoResponse alerta = alertaRiscoService.buscarPorId(id);
        return ResponseEntity.ok(alerta);
    }

    @GetMapping("/regiao/{regiaoId}")
    public ResponseEntity<List<AlertaRiscoResponse>> buscarPorRegiao(@PathVariable Long regiaoId) {
        List<AlertaRiscoResponse> alertas = alertaRiscoService.buscarPorRegiao(regiaoId);
        return ResponseEntity.ok(alertas);
    }

    @GetMapping("/status/{statusAlerta}")
    public ResponseEntity<List<AlertaRiscoResponse>> buscarPorStatus(@PathVariable StatusAlerta statusAlerta) {
        List<AlertaRiscoResponse> alertas = alertaRiscoService.buscarPorStatus(statusAlerta);
        return ResponseEntity.ok(alertas);
    }

    @GetMapping("/nivel/{nivelRisco}")
    public ResponseEntity<List<AlertaRiscoResponse>> buscarPorNivel(@PathVariable NivelRisco nivelRisco) {
        List<AlertaRiscoResponse> alertas = alertaRiscoService.buscarPorNivel(nivelRisco);
        return ResponseEntity.ok(alertas);
    }

    @GetMapping("/tipo/{tipoRisco}")
    public ResponseEntity<List<AlertaRiscoResponse>> buscarPorTipoRisco(@PathVariable TipoRisco tipoRisco) {
        List<AlertaRiscoResponse> alertas = alertaRiscoService.buscarPorTipoRisco(tipoRisco);
        return ResponseEntity.ok(alertas);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlertaRiscoResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AlertaRiscoRequest request
    ) {
        AlertaRiscoResponse alerta = alertaRiscoService.atualizar(id, request);
        return ResponseEntity.ok(alerta);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<AlertaRiscoResponse> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusAlerta statusAlerta
    ) {
        AlertaRiscoResponse alerta = alertaRiscoService.atualizarStatus(id, statusAlerta);
        return ResponseEntity.ok(alerta);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        alertaRiscoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}