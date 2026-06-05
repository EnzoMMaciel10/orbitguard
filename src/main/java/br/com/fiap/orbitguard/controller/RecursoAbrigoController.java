package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.RecursoAbrigoRequest;
import br.com.fiap.orbitguard.dto.response.RecursoAbrigoResponse;
import br.com.fiap.orbitguard.enums.TipoRecurso;
import br.com.fiap.orbitguard.service.RecursoAbrigoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recursos-abrigos")
public class RecursoAbrigoController {

    private final RecursoAbrigoService recursoAbrigoService;

    public RecursoAbrigoController(RecursoAbrigoService recursoAbrigoService) {
        this.recursoAbrigoService = recursoAbrigoService;
    }

    @PostMapping
    public ResponseEntity<RecursoAbrigoResponse> cadastrar(@RequestBody @Valid RecursoAbrigoRequest request) {
        RecursoAbrigoResponse response = recursoAbrigoService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<RecursoAbrigoResponse>> listarTodos() {
        List<RecursoAbrigoResponse> recursos = recursoAbrigoService.listarTodos();
        return ResponseEntity.ok(recursos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecursoAbrigoResponse> buscarPorId(@PathVariable Long id) {
        RecursoAbrigoResponse recurso = recursoAbrigoService.buscarPorId(id);
        return ResponseEntity.ok(recurso);
    }

    @GetMapping("/abrigo/{abrigoId}")
    public ResponseEntity<List<RecursoAbrigoResponse>> buscarPorAbrigo(@PathVariable Long abrigoId) {
        List<RecursoAbrigoResponse> recursos = recursoAbrigoService.buscarPorAbrigo(abrigoId);
        return ResponseEntity.ok(recursos);
    }

    @GetMapping("/tipo/{tipoRecurso}")
    public ResponseEntity<List<RecursoAbrigoResponse>> buscarPorTipoRecurso(@PathVariable TipoRecurso tipoRecurso) {
        List<RecursoAbrigoResponse> recursos = recursoAbrigoService.buscarPorTipoRecurso(tipoRecurso);
        return ResponseEntity.ok(recursos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecursoAbrigoResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid RecursoAbrigoRequest request
    ) {
        RecursoAbrigoResponse recurso = recursoAbrigoService.atualizar(id, request);
        return ResponseEntity.ok(recurso);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        recursoAbrigoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}