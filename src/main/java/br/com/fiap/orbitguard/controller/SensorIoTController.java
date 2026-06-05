package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.SensorIoTRequest;
import br.com.fiap.orbitguard.dto.response.SensorIoTResponse;
import br.com.fiap.orbitguard.enums.TipoSensor;
import br.com.fiap.orbitguard.service.SensorIoTService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensores")
public class SensorIoTController {

    private final SensorIoTService sensorIoTService;

    public SensorIoTController(SensorIoTService sensorIoTService) {
        this.sensorIoTService = sensorIoTService;
    }

    @PostMapping
    public ResponseEntity<SensorIoTResponse> cadastrar(@RequestBody @Valid SensorIoTRequest request) {
        SensorIoTResponse response = sensorIoTService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<SensorIoTResponse>> listarTodos() {
        List<SensorIoTResponse> sensores = sensorIoTService.listarTodos();
        return ResponseEntity.ok(sensores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SensorIoTResponse> buscarPorId(@PathVariable Long id) {
        SensorIoTResponse sensor = sensorIoTService.buscarPorId(id);
        return ResponseEntity.ok(sensor);
    }

    @GetMapping("/codigo/{codigoIdentificacao}")
    public ResponseEntity<SensorIoTResponse> buscarPorCodigoIdentificacao(
            @PathVariable String codigoIdentificacao
    ) {
        SensorIoTResponse sensor = sensorIoTService.buscarPorCodigoIdentificacao(codigoIdentificacao);
        return ResponseEntity.ok(sensor);
    }

    @GetMapping("/regiao/{regiaoId}")
    public ResponseEntity<List<SensorIoTResponse>> buscarPorRegiao(@PathVariable Long regiaoId) {
        List<SensorIoTResponse> sensores = sensorIoTService.buscarPorRegiao(regiaoId);
        return ResponseEntity.ok(sensores);
    }

    @GetMapping("/tipo/{tipoSensor}")
    public ResponseEntity<List<SensorIoTResponse>> buscarPorTipoSensor(@PathVariable TipoSensor tipoSensor) {
        List<SensorIoTResponse> sensores = sensorIoTService.buscarPorTipoSensor(tipoSensor);
        return ResponseEntity.ok(sensores);
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<SensorIoTResponse>> listarAtivos() {
        List<SensorIoTResponse> sensores = sensorIoTService.listarAtivos();
        return ResponseEntity.ok(sensores);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SensorIoTResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid SensorIoTRequest request
    ) {
        SensorIoTResponse sensor = sensorIoTService.atualizar(id, request);
        return ResponseEntity.ok(sensor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        sensorIoTService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}