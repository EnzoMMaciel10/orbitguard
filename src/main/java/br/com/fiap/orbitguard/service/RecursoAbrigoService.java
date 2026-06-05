package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.RecursoAbrigoController;
import br.com.fiap.orbitguard.dto.request.RecursoAbrigoRequest;
import br.com.fiap.orbitguard.dto.response.RecursoAbrigoResponse;
import br.com.fiap.orbitguard.entity.Abrigo;
import br.com.fiap.orbitguard.entity.RecursoAbrigo;
import br.com.fiap.orbitguard.enums.TipoRecurso;
import br.com.fiap.orbitguard.exception.BusinessException;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.RecursoAbrigoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class RecursoAbrigoService {

    private final RecursoAbrigoRepository recursoAbrigoRepository;
    private final AbrigoService abrigoService;

    public RecursoAbrigoService(RecursoAbrigoRepository recursoAbrigoRepository,
                                AbrigoService abrigoService) {
        this.recursoAbrigoRepository = recursoAbrigoRepository;
        this.abrigoService = abrigoService;
    }

    public RecursoAbrigoResponse cadastrar(RecursoAbrigoRequest request) {
        validarQuantidades(request.quantidadeTotal(), request.quantidadeDisponivel());

        Abrigo abrigo = abrigoService.buscarEntidadePorId(request.abrigoId());

        RecursoAbrigo recurso = new RecursoAbrigo();

        recurso.setTipoRecurso(request.tipoRecurso());
        recurso.setNome(request.nome());
        recurso.setQuantidadeTotal(request.quantidadeTotal());
        recurso.setQuantidadeDisponivel(request.quantidadeDisponivel());
        recurso.setUnidadeMedida(request.unidadeMedida());
        recurso.setAbrigo(abrigo);

        RecursoAbrigo recursoSalvo = recursoAbrigoRepository.save(recurso);

        return toResponse(recursoSalvo);
    }

    public List<RecursoAbrigoResponse> listarTodos() {
        return recursoAbrigoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public RecursoAbrigoResponse buscarPorId(Long id) {
        RecursoAbrigo recurso = buscarEntidadePorId(id);
        return toResponse(recurso);
    }

    public List<RecursoAbrigoResponse> buscarPorAbrigo(Long abrigoId) {
        return recursoAbrigoRepository.findByAbrigoId(abrigoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RecursoAbrigoResponse> buscarPorTipoRecurso(TipoRecurso tipoRecurso) {
        return recursoAbrigoRepository.findByTipoRecurso(tipoRecurso)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public RecursoAbrigoResponse atualizar(Long id, RecursoAbrigoRequest request) {
        validarQuantidades(request.quantidadeTotal(), request.quantidadeDisponivel());

        RecursoAbrigo recurso = buscarEntidadePorId(id);
        Abrigo abrigo = abrigoService.buscarEntidadePorId(request.abrigoId());

        recurso.setTipoRecurso(request.tipoRecurso());
        recurso.setNome(request.nome());
        recurso.setQuantidadeTotal(request.quantidadeTotal());
        recurso.setQuantidadeDisponivel(request.quantidadeDisponivel());
        recurso.setUnidadeMedida(request.unidadeMedida());
        recurso.setAbrigo(abrigo);

        RecursoAbrigo recursoAtualizado = recursoAbrigoRepository.save(recurso);

        return toResponse(recursoAtualizado);
    }

    public void deletar(Long id) {
        RecursoAbrigo recurso = buscarEntidadePorId(id);
        recursoAbrigoRepository.delete(recurso);
    }

    public RecursoAbrigo buscarEntidadePorId(Long id) {
        return recursoAbrigoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso de abrigo não encontrado com o ID: " + id));
    }

    private void validarQuantidades(Integer quantidadeTotal, Integer quantidadeDisponivel) {
        if (quantidadeTotal != null && quantidadeDisponivel != null && quantidadeDisponivel > quantidadeTotal) {
            throw new BusinessException("A quantidade disponível não pode ser maior que a quantidade total.");
        }
    }

    private RecursoAbrigoResponse toResponse(RecursoAbrigo recurso) {
        RecursoAbrigoResponse response = new RecursoAbrigoResponse();

        response.setId(recurso.getId());
        response.setTipoRecurso(recurso.getTipoRecurso());
        response.setNome(recurso.getNome());
        response.setQuantidadeTotal(recurso.getQuantidadeTotal());
        response.setQuantidadeDisponivel(recurso.getQuantidadeDisponivel());
        response.setUnidadeMedida(recurso.getUnidadeMedida());
        response.setDataAtualizacao(recurso.getDataAtualizacao());

        if (recurso.getAbrigo() != null) {
            response.setAbrigoId(recurso.getAbrigo().getId());
            response.setNomeAbrigo(recurso.getAbrigo().getNome());

            if (recurso.getAbrigo().getRegiaoMonitorada() != null) {
                response.setRegiaoMonitoradaId(recurso.getAbrigo().getRegiaoMonitorada().getId());
                response.setNomeRegiao(recurso.getAbrigo().getRegiaoMonitorada().getNome());
            }
        }

        response.add(linkTo(methodOn(RecursoAbrigoController.class)
                .buscarPorId(recurso.getId())).withSelfRel());

        response.add(linkTo(methodOn(RecursoAbrigoController.class)
                .listarTodos()).withRel("todos-recursos"));

        if (recurso.getAbrigo() != null) {
            response.add(linkTo(methodOn(RecursoAbrigoController.class)
                    .buscarPorAbrigo(recurso.getAbrigo().getId())).withRel("recursos-do-abrigo"));
        }

        return response;
    }
}