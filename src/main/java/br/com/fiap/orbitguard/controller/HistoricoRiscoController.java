package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.HistoricoRiscoRequest;
import br.com.fiap.orbitguard.dto.response.HistoricoRiscoResponse;
import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.TipoRisco;
import br.com.fiap.orbitguard.service.HistoricoRiscoService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/historicos-risco")
public class HistoricoRiscoController {

    private final HistoricoRiscoService historicoRiscoService;

    public HistoricoRiscoController(HistoricoRiscoService historicoRiscoService) {
        this.historicoRiscoService = historicoRiscoService;
    }

    @PostMapping
    public ResponseEntity<HistoricoRiscoResponse> cadastrar(@RequestBody @Valid HistoricoRiscoRequest request) {
        HistoricoRiscoResponse response = historicoRiscoService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<HistoricoRiscoResponse>> listarTodos() {
        List<HistoricoRiscoResponse> historicos = historicoRiscoService.listarTodos();
        return ResponseEntity.ok(historicos);
    }

    @GetMapping("/regiao/{regiaoId}")
    public ResponseEntity<List<HistoricoRiscoResponse>> buscarPorRegiao(@PathVariable Long regiaoId) {
        List<HistoricoRiscoResponse> historicos = historicoRiscoService.buscarPorRegiao(regiaoId);
        return ResponseEntity.ok(historicos);
    }

    @GetMapping("/tipo/{tipoRisco}")
    public ResponseEntity<List<HistoricoRiscoResponse>> buscarPorTipo(@PathVariable TipoRisco tipoRisco) {
        List<HistoricoRiscoResponse> historicos = historicoRiscoService.buscarPorTipo(tipoRisco);
        return ResponseEntity.ok(historicos);
    }

    @GetMapping("/nivel/{nivelRisco}")
    public ResponseEntity<List<HistoricoRiscoResponse>> buscarPorNivel(@PathVariable NivelRisco nivelRisco) {
        List<HistoricoRiscoResponse> historicos = historicoRiscoService.buscarPorNivel(nivelRisco);
        return ResponseEntity.ok(historicos);
    }

    @DeleteMapping("/regiao/{regiaoId}/data/{dataHoraCalculo}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long regiaoId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataHoraCalculo
    ) {
        historicoRiscoService.deletar(regiaoId, dataHoraCalculo);
        return ResponseEntity.noContent().build();
    }
}