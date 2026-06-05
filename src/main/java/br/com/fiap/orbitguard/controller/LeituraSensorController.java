package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.LeituraSensorRequest;
import br.com.fiap.orbitguard.dto.response.LeituraSensorResponse;
import br.com.fiap.orbitguard.service.LeituraSensorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leituras-sensor")
public class LeituraSensorController {

    private final LeituraSensorService leituraSensorService;

    public LeituraSensorController(LeituraSensorService leituraSensorService) {
        this.leituraSensorService = leituraSensorService;
    }

    @PostMapping
    public ResponseEntity<LeituraSensorResponse> cadastrar(@RequestBody @Valid LeituraSensorRequest request) {
        LeituraSensorResponse response = leituraSensorService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<LeituraSensorResponse>> listarTodos() {
        List<LeituraSensorResponse> leituras = leituraSensorService.listarTodos();
        return ResponseEntity.ok(leituras);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeituraSensorResponse> buscarPorId(@PathVariable Long id) {
        LeituraSensorResponse leitura = leituraSensorService.buscarPorId(id);
        return ResponseEntity.ok(leitura);
    }

    @GetMapping("/sensor/{sensorId}")
    public ResponseEntity<List<LeituraSensorResponse>> buscarPorSensor(@PathVariable Long sensorId) {
        List<LeituraSensorResponse> leituras = leituraSensorService.buscarPorSensor(sensorId);
        return ResponseEntity.ok(leituras);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        leituraSensorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}