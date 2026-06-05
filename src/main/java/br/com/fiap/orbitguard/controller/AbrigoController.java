
package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.AbrigoRequest;
import br.com.fiap.orbitguard.dto.response.AbrigoResponse;
import br.com.fiap.orbitguard.service.AbrigoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/abrigos")
public class AbrigoController {

    private final AbrigoService abrigoService;

    public AbrigoController(AbrigoService abrigoService) {
        this.abrigoService = abrigoService;
    }

    @PostMapping
    public ResponseEntity<AbrigoResponse> cadastrar(@RequestBody @Valid AbrigoRequest request) {
        AbrigoResponse response = abrigoService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AbrigoResponse>> listarTodos() {
        List<AbrigoResponse> abrigos = abrigoService.listarTodos();
        return ResponseEntity.ok(abrigos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AbrigoResponse> buscarPorId(@PathVariable Long id) {
        AbrigoResponse abrigo = abrigoService.buscarPorId(id);
        return ResponseEntity.ok(abrigo);
    }

    @GetMapping("/regiao/{regiaoId}")
    public ResponseEntity<List<AbrigoResponse>> buscarPorRegiao(@PathVariable Long regiaoId) {
        List<AbrigoResponse> abrigos = abrigoService.buscarPorRegiao(regiaoId);
        return ResponseEntity.ok(abrigos);
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<AbrigoResponse>> listarAtivos() {
        List<AbrigoResponse> abrigos = abrigoService.listarAtivos();
        return ResponseEntity.ok(abrigos);
    }

    @GetMapping("/com-vagas")
    public ResponseEntity<List<AbrigoResponse>> listarComVagasDisponiveis() {
        List<AbrigoResponse> abrigos = abrigoService.listarComVagasDisponiveis();
        return ResponseEntity.ok(abrigos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AbrigoResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AbrigoRequest request
    ) {
        AbrigoResponse abrigo = abrigoService.atualizar(id, request);
        return ResponseEntity.ok(abrigo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        abrigoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}