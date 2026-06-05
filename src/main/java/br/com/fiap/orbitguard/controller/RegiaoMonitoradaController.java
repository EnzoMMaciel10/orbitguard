package br.com.fiap.orbitguard.controller;

import br.com.fiap.orbitguard.dto.request.RegiaoMonitoradaRequest;
import br.com.fiap.orbitguard.dto.response.RegiaoMonitoradaResponse;
import br.com.fiap.orbitguard.enums.TipoRisco;
import br.com.fiap.orbitguard.service.RegiaoMonitoradaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import java.util.List;

@RestController
@RequestMapping("/api/regioes")
@RequiredArgsConstructor
public class RegiaoMonitoradaController {

    private final RegiaoMonitoradaService regiaoMonitoradaService;

    @PostMapping
    public ResponseEntity<RegiaoMonitoradaResponse> cadastrar(
            @RequestBody @Valid RegiaoMonitoradaRequest request
    ) {
        RegiaoMonitoradaResponse response = regiaoMonitoradaService.cadastrar(request);
        adicionarLinks(response);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<RegiaoMonitoradaResponse>> listarTodos() {
        List<RegiaoMonitoradaResponse> regioes = regiaoMonitoradaService.listarTodos();

        regioes.forEach(this::adicionarLinks);

        return ResponseEntity.ok(regioes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegiaoMonitoradaResponse> buscarPorId(@PathVariable Long id) {
        RegiaoMonitoradaResponse response = regiaoMonitoradaService.buscarPorId(id);
        adicionarLinks(response);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/cidade/{cidade}")
    public ResponseEntity<List<RegiaoMonitoradaResponse>> buscarPorCidade(@PathVariable String cidade) {
        List<RegiaoMonitoradaResponse> regioes = regiaoMonitoradaService.buscarPorCidade(cidade);

        regioes.forEach(this::adicionarLinks);

        return ResponseEntity.ok(regioes);
    }

    @GetMapping("/tipo-risco/{tipoRisco}")
    public ResponseEntity<List<RegiaoMonitoradaResponse>> buscarPorTipoRisco(@PathVariable TipoRisco tipoRisco) {
        List<RegiaoMonitoradaResponse> regioes = regiaoMonitoradaService.buscarPorTipoRisco(tipoRisco);

        regioes.forEach(this::adicionarLinks);

        return ResponseEntity.ok(regioes);
    }

    @GetMapping("/ativas")
    public ResponseEntity<List<RegiaoMonitoradaResponse>> listarAtivas() {
        List<RegiaoMonitoradaResponse> regioes = regiaoMonitoradaService.listarAtivas();

        regioes.forEach(this::adicionarLinks);

        return ResponseEntity.ok(regioes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegiaoMonitoradaResponse> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid RegiaoMonitoradaRequest request
    ) {
        RegiaoMonitoradaResponse response = regiaoMonitoradaService.atualizar(id, request);
        adicionarLinks(response);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        regiaoMonitoradaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private void adicionarLinks(RegiaoMonitoradaResponse response) {
        response.add(linkTo(methodOn(RegiaoMonitoradaController.class)
                .buscarPorId(response.getId())).withSelfRel());

        response.add(linkTo(methodOn(RegiaoMonitoradaController.class)
                .listarTodos()).withRel("listar-todas-regioes"));

        response.add(linkTo(methodOn(RegiaoMonitoradaController.class)
                .listarAtivas()).withRel("listar-regioes-ativas"));
    }
}