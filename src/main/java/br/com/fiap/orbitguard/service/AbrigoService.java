package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.AbrigoController;
import br.com.fiap.orbitguard.dto.request.AbrigoRequest;
import br.com.fiap.orbitguard.dto.response.AbrigoResponse;
import br.com.fiap.orbitguard.entity.Abrigo;
import br.com.fiap.orbitguard.entity.Endereco;
import br.com.fiap.orbitguard.entity.RegiaoMonitorada;
import br.com.fiap.orbitguard.exception.BusinessException;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.AbrigoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class AbrigoService {

    private final AbrigoRepository abrigoRepository;
    private final RegiaoMonitoradaService regiaoMonitoradaService;

    public AbrigoService(AbrigoRepository abrigoRepository,
                         RegiaoMonitoradaService regiaoMonitoradaService) {
        this.abrigoRepository = abrigoRepository;
        this.regiaoMonitoradaService = regiaoMonitoradaService;
    }

    public AbrigoResponse cadastrar(AbrigoRequest request) {
        validarCapacidadeEVagas(request.capacidadeTotal(), request.vagasDisponiveis());

        RegiaoMonitorada regiao = regiaoMonitoradaService.buscarEntidadePorId(request.regiaoMonitoradaId());

        Abrigo abrigo = new Abrigo();

        abrigo.setNome(request.nome());
        abrigo.setResponsavel(request.responsavel());
        abrigo.setTelefone(request.telefone());
        abrigo.setCapacidadeTotal(request.capacidadeTotal());
        abrigo.setVagasDisponiveis(request.vagasDisponiveis());
        abrigo.setAtivo(request.ativo());
        abrigo.setEndereco(criarEndereco(request));
        abrigo.setRegiaoMonitorada(regiao);

        Abrigo abrigoSalvo = abrigoRepository.save(abrigo);

        return toResponse(abrigoSalvo);
    }

    public List<AbrigoResponse> listarTodos() {
        return abrigoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AbrigoResponse buscarPorId(Long id) {
        Abrigo abrigo = buscarEntidadePorId(id);
        return toResponse(abrigo);
    }

    public List<AbrigoResponse> buscarPorRegiao(Long regiaoId) {
        return abrigoRepository.findByRegiaoMonitoradaId(regiaoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AbrigoResponse> listarAtivos() {
        return abrigoRepository.findByAtivoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<AbrigoResponse> listarComVagasDisponiveis() {
        return abrigoRepository.findByVagasDisponiveisGreaterThan(0)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AbrigoResponse atualizar(Long id, AbrigoRequest request) {
        validarCapacidadeEVagas(request.capacidadeTotal(), request.vagasDisponiveis());

        Abrigo abrigo = buscarEntidadePorId(id);
        RegiaoMonitorada regiao = regiaoMonitoradaService.buscarEntidadePorId(request.regiaoMonitoradaId());

        abrigo.setNome(request.nome());
        abrigo.setResponsavel(request.responsavel());
        abrigo.setTelefone(request.telefone());
        abrigo.setCapacidadeTotal(request.capacidadeTotal());
        abrigo.setVagasDisponiveis(request.vagasDisponiveis());
        abrigo.setAtivo(request.ativo());
        abrigo.setEndereco(criarEndereco(request));
        abrigo.setRegiaoMonitorada(regiao);

        Abrigo abrigoAtualizado = abrigoRepository.save(abrigo);

        return toResponse(abrigoAtualizado);
    }

    public void deletar(Long id) {
        Abrigo abrigo = buscarEntidadePorId(id);
        abrigoRepository.delete(abrigo);
    }

    public Abrigo buscarEntidadePorId(Long id) {
        return abrigoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Abrigo não encontrado com o ID: " + id));
    }

    private void validarCapacidadeEVagas(Integer capacidadeTotal, Integer vagasDisponiveis) {
        if (capacidadeTotal != null && vagasDisponiveis != null && vagasDisponiveis > capacidadeTotal) {
            throw new BusinessException("As vagas disponíveis não podem ser maiores que a capacidade total.");
        }
    }

    private Endereco criarEndereco(AbrigoRequest request) {
        Endereco endereco = new Endereco();

        endereco.setLogradouro(request.logradouro());
        endereco.setNumero(request.numero());
        endereco.setBairro(request.bairro());
        endereco.setCidade(request.cidade());
        endereco.setEstado(request.estado());
        endereco.setCep(request.cep());

        return endereco;
    }

    private AbrigoResponse toResponse(Abrigo abrigo) {
        AbrigoResponse response = new AbrigoResponse();

        response.setId(abrigo.getId());
        response.setNome(abrigo.getNome());
        response.setResponsavel(abrigo.getResponsavel());
        response.setTelefone(abrigo.getTelefone());
        response.setCapacidadeTotal(abrigo.getCapacidadeTotal());
        response.setVagasDisponiveis(abrigo.getVagasDisponiveis());
        response.setAtivo(abrigo.getAtivo());
        response.setDataCadastro(abrigo.getDataCadastro());

        if (abrigo.getEndereco() != null) {
            response.setLogradouro(abrigo.getEndereco().getLogradouro());
            response.setNumero(abrigo.getEndereco().getNumero());
            response.setBairro(abrigo.getEndereco().getBairro());
            response.setCidade(abrigo.getEndereco().getCidade());
            response.setEstado(abrigo.getEndereco().getEstado());
            response.setCep(abrigo.getEndereco().getCep());
        }

        if (abrigo.getRegiaoMonitorada() != null) {
            response.setRegiaoMonitoradaId(abrigo.getRegiaoMonitorada().getId());
            response.setNomeRegiao(abrigo.getRegiaoMonitorada().getNome());
            response.setCidadeRegiao(abrigo.getRegiaoMonitorada().getCidade());
            response.setEstadoRegiao(abrigo.getRegiaoMonitorada().getEstado());
        }

        response.add(linkTo(methodOn(AbrigoController.class)
                .buscarPorId(abrigo.getId())).withSelfRel());

        response.add(linkTo(methodOn(AbrigoController.class)
                .listarTodos()).withRel("todos-abrigos"));

        response.add(linkTo(methodOn(AbrigoController.class)
                .listarAtivos()).withRel("abrigos-ativos"));

        response.add(linkTo(methodOn(AbrigoController.class)
                .listarComVagasDisponiveis()).withRel("abrigos-com-vagas"));

        if (abrigo.getRegiaoMonitorada() != null) {
            response.add(linkTo(methodOn(AbrigoController.class)
                    .buscarPorRegiao(abrigo.getRegiaoMonitorada().getId())).withRel("abrigos-da-regiao"));
        }

        return response;
    }
}