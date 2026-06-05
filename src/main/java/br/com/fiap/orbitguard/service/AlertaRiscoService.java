package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.AlertaRiscoController;
import br.com.fiap.orbitguard.dto.request.AlertaRiscoRequest;
import br.com.fiap.orbitguard.dto.response.AlertaRiscoResponse;
import br.com.fiap.orbitguard.entity.AlertaRisco;
import br.com.fiap.orbitguard.entity.RegiaoMonitorada;
import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.StatusAlerta;
import br.com.fiap.orbitguard.enums.TipoRisco;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.AlertaRiscoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class AlertaRiscoService {

    private final AlertaRiscoRepository alertaRiscoRepository;
    private final RegiaoMonitoradaService regiaoMonitoradaService;

    public AlertaRiscoService(AlertaRiscoRepository alertaRiscoRepository,
                              RegiaoMonitoradaService regiaoMonitoradaService) {
        this.alertaRiscoRepository = alertaRiscoRepository;
        this.regiaoMonitoradaService = regiaoMonitoradaService;
    }

    public AlertaRiscoResponse cadastrar(AlertaRiscoRequest request) {
        RegiaoMonitorada regiao = regiaoMonitoradaService.buscarEntidadePorId(request.regiaoMonitoradaId());

        AlertaRisco alerta = new AlertaRisco();

        alerta.setTitulo(request.titulo());
        alerta.setDescricao(request.descricao());
        alerta.setTipoRisco(request.tipoRisco());
        alerta.setNivelRisco(request.nivelRisco());
        alerta.setStatusAlerta(request.statusAlerta());
        alerta.setScoreRisco(request.scoreRisco());
        alerta.setRecomendacao(request.recomendacao());
        alerta.setRegiaoMonitorada(regiao);

        AlertaRisco alertaSalvo = alertaRiscoRepository.save(alerta);

        return toResponse(alertaSalvo);
    }

    public List<AlertaRiscoResponse> listarTodos() {
        return alertaRiscoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AlertaRiscoResponse buscarPorId(Long id) {
        AlertaRisco alerta = buscarEntidadePorId(id);
        return toResponse(alerta);
    }

    public List<AlertaRiscoResponse> buscarPorRegiao(Long regiaoId) {
        return alertaRiscoRepository.findByRegiaoMonitoradaId(regiaoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AlertaRiscoResponse> buscarPorStatus(StatusAlerta statusAlerta) {
        return alertaRiscoRepository.findByStatusAlerta(statusAlerta)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AlertaRiscoResponse> buscarPorNivel(NivelRisco nivelRisco) {
        return alertaRiscoRepository.findByNivelRisco(nivelRisco)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AlertaRiscoResponse> buscarPorTipoRisco(TipoRisco tipoRisco) {
        return alertaRiscoRepository.findByTipoRisco(tipoRisco)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AlertaRiscoResponse atualizar(Long id, AlertaRiscoRequest request) {
        AlertaRisco alerta = buscarEntidadePorId(id);
        RegiaoMonitorada regiao = regiaoMonitoradaService.buscarEntidadePorId(request.regiaoMonitoradaId());

        alerta.setTitulo(request.titulo());
        alerta.setDescricao(request.descricao());
        alerta.setTipoRisco(request.tipoRisco());
        alerta.setNivelRisco(request.nivelRisco());
        alerta.setStatusAlerta(request.statusAlerta());
        alerta.setScoreRisco(request.scoreRisco());
        alerta.setRecomendacao(request.recomendacao());
        alerta.setRegiaoMonitorada(regiao);

        AlertaRisco alertaAtualizado = alertaRiscoRepository.save(alerta);

        return toResponse(alertaAtualizado);
    }

    public AlertaRiscoResponse atualizarStatus(Long id, StatusAlerta statusAlerta) {
        AlertaRisco alerta = buscarEntidadePorId(id);

        alerta.setStatusAlerta(statusAlerta);

        AlertaRisco alertaAtualizado = alertaRiscoRepository.save(alerta);

        return toResponse(alertaAtualizado);
    }

    public void deletar(Long id) {
        AlertaRisco alerta = buscarEntidadePorId(id);
        alertaRiscoRepository.delete(alerta);
    }

    public AlertaRisco buscarEntidadePorId(Long id) {
        return alertaRiscoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Alerta de risco não encontrado com o ID: " + id));
    }

    private AlertaRiscoResponse toResponse(AlertaRisco alerta) {
        AlertaRiscoResponse response = new AlertaRiscoResponse();

        response.setId(alerta.getId());
        response.setTitulo(alerta.getTitulo());
        response.setDescricao(alerta.getDescricao());
        response.setTipoRisco(alerta.getTipoRisco());
        response.setNivelRisco(alerta.getNivelRisco());
        response.setStatusAlerta(alerta.getStatusAlerta());
        response.setScoreRisco(alerta.getScoreRisco());
        response.setRecomendacao(alerta.getRecomendacao());
        response.setDataCriacao(alerta.getDataCriacao());
        response.setDataAtualizacao(alerta.getDataAtualizacao());

        if (alerta.getRegiaoMonitorada() != null) {
            response.setRegiaoMonitoradaId(alerta.getRegiaoMonitorada().getId());
            response.setNomeRegiao(alerta.getRegiaoMonitorada().getNome());
            response.setCidadeRegiao(alerta.getRegiaoMonitorada().getCidade());
            response.setEstadoRegiao(alerta.getRegiaoMonitorada().getEstado());
        }

        response.add(linkTo(methodOn(AlertaRiscoController.class)
                .buscarPorId(alerta.getId())).withSelfRel());

        response.add(linkTo(methodOn(AlertaRiscoController.class)
                .listarTodos()).withRel("todos-alertas"));

        if (alerta.getRegiaoMonitorada() != null) {
            response.add(linkTo(methodOn(AlertaRiscoController.class)
                    .buscarPorRegiao(alerta.getRegiaoMonitorada().getId())).withRel("alertas-da-regiao"));
        }

        return response;
    }
}