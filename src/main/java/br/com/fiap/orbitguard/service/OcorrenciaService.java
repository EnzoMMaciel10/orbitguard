package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.OcorrenciaController;
import br.com.fiap.orbitguard.dto.request.OcorrenciaRequest;
import br.com.fiap.orbitguard.dto.response.OcorrenciaResponse;
import br.com.fiap.orbitguard.entity.AlertaRisco;
import br.com.fiap.orbitguard.entity.Ocorrencia;
import br.com.fiap.orbitguard.entity.RegiaoMonitorada;
import br.com.fiap.orbitguard.entity.Usuario;
import br.com.fiap.orbitguard.enums.StatusOcorrencia;
import br.com.fiap.orbitguard.enums.TipoOcorrencia;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.AlertaRiscoRepository;
import br.com.fiap.orbitguard.repository.OcorrenciaRepository;
import br.com.fiap.orbitguard.repository.RegiaoMonitoradaRepository;
import br.com.fiap.orbitguard.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Service
public class OcorrenciaService {

    private final OcorrenciaRepository ocorrenciaRepository;
    private final UsuarioRepository usuarioRepository;
    private final RegiaoMonitoradaRepository regiaoMonitoradaRepository;
    private final AlertaRiscoRepository alertaRiscoRepository;

    public OcorrenciaService(
            OcorrenciaRepository ocorrenciaRepository,
            UsuarioRepository usuarioRepository,
            RegiaoMonitoradaRepository regiaoMonitoradaRepository,
            AlertaRiscoRepository alertaRiscoRepository
    ) {
        this.ocorrenciaRepository = ocorrenciaRepository;
        this.usuarioRepository = usuarioRepository;
        this.regiaoMonitoradaRepository = regiaoMonitoradaRepository;
        this.alertaRiscoRepository = alertaRiscoRepository;
    }

    public OcorrenciaResponse cadastrar(OcorrenciaRequest request) {
        Usuario usuario = buscarUsuarioPorId(request.usuarioId());
        RegiaoMonitorada regiaoMonitorada = buscarRegiaoPorId(request.regiaoMonitoradaId());
        AlertaRisco alertaRisco = buscarAlertaOpcional(request.alertaRiscoId());

        Ocorrencia ocorrencia = Ocorrencia.builder()
                .titulo(request.titulo())
                .descricao(request.descricao())
                .tipoOcorrencia(request.tipoOcorrencia())
                .statusOcorrencia(
                        request.statusOcorrencia() != null
                                ? request.statusOcorrencia()
                                : StatusOcorrencia.REGISTRADA
                )
                .usuario(usuario)
                .regiaoMonitorada(regiaoMonitorada)
                .alertaRisco(alertaRisco)
                .build();

        Ocorrencia ocorrenciaSalva = ocorrenciaRepository.save(ocorrencia);

        return toResponse(ocorrenciaSalva);
    }

    public List<OcorrenciaResponse> listarTodos() {
        return ocorrenciaRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public OcorrenciaResponse buscarPorId(Long id) {
        Ocorrencia ocorrencia = buscarEntidadePorId(id);
        return toResponse(ocorrencia);
    }

    public List<OcorrenciaResponse> buscarPorUsuario(Long usuarioId) {
        return ocorrenciaRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<OcorrenciaResponse> buscarPorRegiao(Long regiaoId) {
        return ocorrenciaRepository.findByRegiaoMonitoradaId(regiaoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<OcorrenciaResponse> buscarPorAlerta(Long alertaId) {
        return ocorrenciaRepository.findByAlertaRiscoId(alertaId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<OcorrenciaResponse> buscarPorStatus(StatusOcorrencia statusOcorrencia) {
        return ocorrenciaRepository.findByStatusOcorrencia(statusOcorrencia)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<OcorrenciaResponse> buscarPorTipo(TipoOcorrencia tipoOcorrencia) {
        return ocorrenciaRepository.findByTipoOcorrencia(tipoOcorrencia)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public OcorrenciaResponse atualizar(Long id, OcorrenciaRequest request) {
        Ocorrencia ocorrencia = buscarEntidadePorId(id);

        Usuario usuario = buscarUsuarioPorId(request.usuarioId());
        RegiaoMonitorada regiaoMonitorada = buscarRegiaoPorId(request.regiaoMonitoradaId());
        AlertaRisco alertaRisco = buscarAlertaOpcional(request.alertaRiscoId());

        ocorrencia.setTitulo(request.titulo());
        ocorrencia.setDescricao(request.descricao());
        ocorrencia.setTipoOcorrencia(request.tipoOcorrencia());
        ocorrencia.setStatusOcorrencia(
                request.statusOcorrencia() != null
                        ? request.statusOcorrencia()
                        : ocorrencia.getStatusOcorrencia()
        );
        ocorrencia.setUsuario(usuario);
        ocorrencia.setRegiaoMonitorada(regiaoMonitorada);
        ocorrencia.setAlertaRisco(alertaRisco);

        Ocorrencia ocorrenciaAtualizada = ocorrenciaRepository.save(ocorrencia);

        return toResponse(ocorrenciaAtualizada);
    }

    public void deletar(Long id) {
        Ocorrencia ocorrencia = buscarEntidadePorId(id);
        ocorrenciaRepository.delete(ocorrencia);
    }

    public Ocorrencia buscarEntidadePorId(Long id) {
        return ocorrenciaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ocorrência não encontrada com ID: " + id));
    }

    private Usuario buscarUsuarioPorId(Long usuarioId) {
        return usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com ID: " + usuarioId));
    }

    private RegiaoMonitorada buscarRegiaoPorId(Long regiaoId) {
        return regiaoMonitoradaRepository.findById(regiaoId)
                .orElseThrow(() -> new ResourceNotFoundException("Região monitorada não encontrada com ID: " + regiaoId));
    }

    private AlertaRisco buscarAlertaOpcional(Long alertaId) {
        if (alertaId == null) {
            return null;
        }

        return alertaRiscoRepository.findById(alertaId)
                .orElseThrow(() -> new ResourceNotFoundException("Alerta de risco não encontrado com ID: " + alertaId));
    }

    private OcorrenciaResponse toResponse(Ocorrencia ocorrencia) {
        Long alertaId = null;
        String tituloAlerta = null;

        if (ocorrencia.getAlertaRisco() != null) {
            alertaId = ocorrencia.getAlertaRisco().getId();
            tituloAlerta = ocorrencia.getAlertaRisco().getTitulo();
        }

        OcorrenciaResponse response = new OcorrenciaResponse(
                ocorrencia.getId(),
                ocorrencia.getTitulo(),
                ocorrencia.getDescricao(),
                ocorrencia.getTipoOcorrencia(),
                ocorrencia.getStatusOcorrencia(),
                ocorrencia.getDataRegistro(),
                ocorrencia.getDataAtualizacao(),
                ocorrencia.getUsuario().getId(),
                ocorrencia.getUsuario().getNome(),
                ocorrencia.getRegiaoMonitorada().getId(),
                ocorrencia.getRegiaoMonitorada().getNome(),
                alertaId,
                tituloAlerta
        );

        response.add(linkTo(methodOn(OcorrenciaController.class).buscarPorId(ocorrencia.getId())).withSelfRel());
        response.add(linkTo(methodOn(OcorrenciaController.class).listarTodos()).withRel("ocorrencias"));
        response.add(linkTo(methodOn(OcorrenciaController.class).buscarPorUsuario(ocorrencia.getUsuario().getId())).withRel("ocorrencias-por-usuario"));
        response.add(linkTo(methodOn(OcorrenciaController.class).buscarPorRegiao(ocorrencia.getRegiaoMonitorada().getId())).withRel("ocorrencias-por-regiao"));

        return response;
    }
}