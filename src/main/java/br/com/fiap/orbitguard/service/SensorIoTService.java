package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.SensorIoTController;
import br.com.fiap.orbitguard.dto.request.SensorIoTRequest;
import br.com.fiap.orbitguard.dto.response.SensorIoTResponse;
import br.com.fiap.orbitguard.entity.RegiaoMonitorada;
import br.com.fiap.orbitguard.entity.SensorIoT;
import br.com.fiap.orbitguard.enums.TipoSensor;
import br.com.fiap.orbitguard.exception.BusinessException;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.SensorIoTRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class SensorIoTService {

    private final SensorIoTRepository sensorIoTRepository;
    private final RegiaoMonitoradaService regiaoMonitoradaService;

    public SensorIoTService(SensorIoTRepository sensorIoTRepository,
                            RegiaoMonitoradaService regiaoMonitoradaService) {
        this.sensorIoTRepository = sensorIoTRepository;
        this.regiaoMonitoradaService = regiaoMonitoradaService;
    }

    public SensorIoTResponse cadastrar(SensorIoTRequest request) {
        if (sensorIoTRepository.existsByCodigoIdentificacao(request.codigoIdentificacao())) {
            throw new BusinessException("Já existe um sensor cadastrado com este código de identificação.");
        }

        RegiaoMonitorada regiao = regiaoMonitoradaService.buscarEntidadePorId(request.regiaoMonitoradaId());

        SensorIoT sensor = new SensorIoT();

        sensor.setNome(request.nome());
        sensor.setCodigoIdentificacao(request.codigoIdentificacao());
        sensor.setTipoSensor(request.tipoSensor());
        sensor.setLocalInstalacao(request.localInstalacao());
        sensor.setAtivo(request.ativo());
        sensor.setRegiaoMonitorada(regiao);

        SensorIoT sensorSalvo = sensorIoTRepository.save(sensor);

        return toResponse(sensorSalvo);
    }

    public List<SensorIoTResponse> listarTodos() {
        return sensorIoTRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SensorIoTResponse buscarPorId(Long id) {
        SensorIoT sensor = buscarEntidadePorId(id);
        return toResponse(sensor);
    }

    public SensorIoTResponse buscarPorCodigoIdentificacao(String codigoIdentificacao) {
        SensorIoT sensor = sensorIoTRepository.findByCodigoIdentificacao(codigoIdentificacao)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Sensor não encontrado com o código: " + codigoIdentificacao
                ));

        return toResponse(sensor);
    }

    public List<SensorIoTResponse> buscarPorRegiao(Long regiaoId) {
        return sensorIoTRepository.findByRegiaoMonitoradaId(regiaoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<SensorIoTResponse> buscarPorTipoSensor(TipoSensor tipoSensor) {
        return sensorIoTRepository.findByTipoSensor(tipoSensor)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<SensorIoTResponse> listarAtivos() {
        return sensorIoTRepository.findByAtivoTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public SensorIoTResponse atualizar(Long id, SensorIoTRequest request) {
        SensorIoT sensor = buscarEntidadePorId(id);

        if (!sensor.getCodigoIdentificacao().equalsIgnoreCase(request.codigoIdentificacao())
                && sensorIoTRepository.existsByCodigoIdentificacao(request.codigoIdentificacao())) {
            throw new BusinessException("Já existe outro sensor cadastrado com este código de identificação.");
        }

        RegiaoMonitorada regiao = regiaoMonitoradaService.buscarEntidadePorId(request.regiaoMonitoradaId());

        sensor.setNome(request.nome());
        sensor.setCodigoIdentificacao(request.codigoIdentificacao());
        sensor.setTipoSensor(request.tipoSensor());
        sensor.setLocalInstalacao(request.localInstalacao());
        sensor.setAtivo(request.ativo());
        sensor.setRegiaoMonitorada(regiao);

        SensorIoT sensorAtualizado = sensorIoTRepository.save(sensor);

        return toResponse(sensorAtualizado);
    }

    public void deletar(Long id) {
        SensorIoT sensor = buscarEntidadePorId(id);
        sensorIoTRepository.delete(sensor);
    }

    public SensorIoT buscarEntidadePorId(Long id) {
        return sensorIoTRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor IoT não encontrado com o ID: " + id));
    }

    private SensorIoTResponse toResponse(SensorIoT sensor) {
        SensorIoTResponse response = new SensorIoTResponse();

        response.setId(sensor.getId());
        response.setNome(sensor.getNome());
        response.setCodigoIdentificacao(sensor.getCodigoIdentificacao());
        response.setTipoSensor(sensor.getTipoSensor());
        response.setLocalInstalacao(sensor.getLocalInstalacao());
        response.setAtivo(sensor.getAtivo());
        response.setDataInstalacao(sensor.getDataInstalacao());

        if (sensor.getRegiaoMonitorada() != null) {
            response.setRegiaoMonitoradaId(sensor.getRegiaoMonitorada().getId());
            response.setNomeRegiao(sensor.getRegiaoMonitorada().getNome());
        }

        response.add(linkTo(methodOn(SensorIoTController.class)
                .buscarPorId(sensor.getId())).withSelfRel());

        response.add(linkTo(methodOn(SensorIoTController.class)
                .listarTodos()).withRel("todos-sensores"));

        response.add(linkTo(methodOn(SensorIoTController.class)
                .listarAtivos()).withRel("sensores-ativos"));

        return response;
    }
}