package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.OcorrenciaRequest;
import br.com.fiap.orbitguard.dto.response.OcorrenciaResponse;
import br.com.fiap.orbitguard.enums.StatusOcorrencia;
import br.com.fiap.orbitguard.enums.TipoOcorrencia;
import br.com.fiap.orbitguard.service.OcorrenciaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import java.util.List;

@RestController
@RequestMapping("/api/ocorrencias")
public class OcorrenciaController {

    private final OcorrenciaService ocorrenciaService;

    public OcorrenciaController(OcorrenciaService ocorrenciaService) {
        this.ocorrenciaService = ocorrenciaService;
    }

    @PostMapping
    public ResponseEntity<OcorrenciaResponse> cadastrar(@RequestBody @Valid OcorrenciaRequest request) {
        OcorrenciaResponse response = ocorrenciaService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<OcorrenciaResponse>> listarTodos() {
        List<OcorrenciaResponse> ocorrencias = ocorrenciaService.listarTodos();
        return ResponseEntity.ok(ocorrencias);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OcorrenciaResponse> buscarPorId(@PathVariable Long id) {
        OcorrenciaResponse response = ocorrenciaService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<OcorrenciaResponse>> buscarPorUsuario(@PathVariable Long usuarioId) {
        List<OcorrenciaResponse> ocorrencias = ocorrenciaService.buscarPorUsuario(usuarioId);
        return ResponseEntity.ok(ocorrencias);
    }

    @GetMapping("/regiao/{regiaoId}")
    public ResponseEntity<List<OcorrenciaResponse>> buscarPorRegiao(@PathVariable Long regiaoId) {
        List<OcorrenciaResponse> ocorrencias = ocorrenciaService.buscarPorRegiao(regiaoId);
        return ResponseEntity.ok(ocorrencias);
    }

    @GetMapping("/alerta/{alertaId}")
    public ResponseEntity<List<OcorrenciaResponse>> buscarPorAlerta(@PathVariable Long alertaId) {
        List<OcorrenciaResponse> ocorrencias = ocorrenciaService.buscarPorAlerta(alertaId);
        return ResponseEntity.ok(ocorrencias);
    }

    @GetMapping("/status/{statusOcorrencia}")
    public ResponseEntity<List<OcorrenciaResponse>> buscarPorStatus(@PathVariable StatusOcorrencia statusOcorrencia) {
        List<OcorrenciaResponse> ocorrencias = ocorrenciaService.buscarPorStatus(statusOcorrencia);
        return ResponseEntity.ok(ocorrencias);
    }

    @GetMapping("/tipo/{tipoOcorrencia}")
    public ResponseEntity<List<OcorrenciaResponse>> buscarPorTipo(@PathVariable TipoOcorrencia tipoOcorrencia) {
        List<OcorrenciaResponse> ocorrencias = ocorrenciaService.buscarPorTipo(tipoOcorrencia);
        return ResponseEntity.ok(ocorrencias);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OcorrenciaResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid OcorrenciaRequest request
    ) {
        OcorrenciaResponse response = ocorrenciaService.atualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        ocorrenciaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}