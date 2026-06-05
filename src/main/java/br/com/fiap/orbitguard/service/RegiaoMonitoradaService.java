package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.RegiaoMonitoradaController;
import br.com.fiap.orbitguard.dto.request.RegiaoMonitoradaRequest;
import br.com.fiap.orbitguard.dto.response.RegiaoMonitoradaResponse;
import br.com.fiap.orbitguard.entity.RegiaoMonitorada;
import br.com.fiap.orbitguard.enums.TipoRisco;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.RegiaoMonitoradaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class RegiaoMonitoradaService {

    private final RegiaoMonitoradaRepository regiaoMonitoradaRepository;

    public RegiaoMonitoradaService(RegiaoMonitoradaRepository regiaoMonitoradaRepository) {
        this.regiaoMonitoradaRepository = regiaoMonitoradaRepository;
    }

    public RegiaoMonitoradaResponse cadastrar(RegiaoMonitoradaRequest request) {
        RegiaoMonitorada regiao = new RegiaoMonitorada();

        regiao.setNome(request.nome());
        regiao.setCidade(request.cidade());
        regiao.setEstado(request.estado());
        regiao.setBairro(request.bairro());
        regiao.setLatitude(request.latitude());
        regiao.setLongitude(request.longitude());
        regiao.setTipoRiscoPrincipal(request.tipoRiscoPrincipal());
        regiao.setDescricao(request.descricao());
        regiao.setAtiva(request.ativa());

        RegiaoMonitorada regiaoSalva = regiaoMonitoradaRepository.save(regiao);

        return toResponse(regiaoSalva);
    }

    public List<RegiaoMonitoradaResponse> listarTodos() {
        return regiaoMonitoradaRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public RegiaoMonitoradaResponse buscarPorId(Long id) {
        RegiaoMonitorada regiao = buscarEntidadePorId(id);
        return toResponse(regiao);
    }

    public List<RegiaoMonitoradaResponse> buscarPorCidade(String cidade) {
        return regiaoMonitoradaRepository.findByCidadeIgnoreCase(cidade)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RegiaoMonitoradaResponse> buscarPorTipoRisco(TipoRisco tipoRisco) {
        return regiaoMonitoradaRepository.findByTipoRiscoPrincipal(tipoRisco)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RegiaoMonitoradaResponse> listarAtivas() {
        return regiaoMonitoradaRepository.findByAtivaTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public RegiaoMonitoradaResponse atualizar(Long id, RegiaoMonitoradaRequest request) {
        RegiaoMonitorada regiao = buscarEntidadePorId(id);

        regiao.setNome(request.nome());
        regiao.setCidade(request.cidade());
        regiao.setEstado(request.estado());
        regiao.setBairro(request.bairro());
        regiao.setLatitude(request.latitude());
        regiao.setLongitude(request.longitude());
        regiao.setTipoRiscoPrincipal(request.tipoRiscoPrincipal());
        regiao.setDescricao(request.descricao());
        regiao.setAtiva(request.ativa());

        RegiaoMonitorada regiaoAtualizada = regiaoMonitoradaRepository.save(regiao);

        return toResponse(regiaoAtualizada);
    }

    public void deletar(Long id) {
        RegiaoMonitorada regiao = buscarEntidadePorId(id);
        regiaoMonitoradaRepository.delete(regiao);
    }

    public RegiaoMonitorada buscarEntidadePorId(Long id) {
        return regiaoMonitoradaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Região monitorada não encontrada com o ID: " + id));
    }

    private RegiaoMonitoradaResponse toResponse(RegiaoMonitorada regiao) {
        RegiaoMonitoradaResponse response = new RegiaoMonitoradaResponse();

        response.setId(regiao.getId());
        response.setNome(regiao.getNome());
        response.setCidade(regiao.getCidade());
        response.setEstado(regiao.getEstado());
        response.setBairro(regiao.getBairro());
        response.setLatitude(regiao.getLatitude());
        response.setLongitude(regiao.getLongitude());
        response.setTipoRiscoPrincipal(regiao.getTipoRiscoPrincipal());
        response.setDescricao(regiao.getDescricao());
        response.setAtiva(regiao.getAtiva());
        response.setDataCadastro(regiao.getDataCadastro());

        response.add(linkTo(methodOn(RegiaoMonitoradaController.class)
                .buscarPorId(regiao.getId())).withSelfRel());

        response.add(linkTo(methodOn(RegiaoMonitoradaController.class)
                .listarTodos()).withRel("todas-regioes"));

        response.add(linkTo(methodOn(RegiaoMonitoradaController.class)
                .listarAtivas()).withRel("regioes-ativas"));

        return response;
    }
}