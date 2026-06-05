package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.LeituraSensorController;
import br.com.fiap.orbitguard.dto.request.LeituraSensorRequest;
import br.com.fiap.orbitguard.dto.response.LeituraSensorResponse;
import br.com.fiap.orbitguard.entity.LeituraSensor;
import br.com.fiap.orbitguard.entity.SensorIoT;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.LeituraSensorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class LeituraSensorService {

    private final LeituraSensorRepository leituraSensorRepository;
    private final SensorIoTService sensorIoTService;

    public LeituraSensorService(LeituraSensorRepository leituraSensorRepository,
                                SensorIoTService sensorIoTService) {
        this.leituraSensorRepository = leituraSensorRepository;
        this.sensorIoTService = sensorIoTService;
    }

    public LeituraSensorResponse cadastrar(LeituraSensorRequest request) {
        SensorIoT sensor = sensorIoTService.buscarEntidadePorId(request.sensorId());

        LeituraSensor leitura = new LeituraSensor();

        leitura.setTemperatura(request.temperatura());
        leitura.setUmidade(request.umidade());
        leitura.setNivelAgua(request.nivelAgua());
        leitura.setChuvaMm(request.chuvaMm());
        leitura.setQualidadeAr(request.qualidadeAr());
        leitura.setFumacaDetectada(Boolean.TRUE.equals(request.fumacaDetectada()));
        leitura.setSensor(sensor);

        LeituraSensor leituraSalva = leituraSensorRepository.save(leitura);

        return toResponse(leituraSalva);
    }

    public List<LeituraSensorResponse> listarTodos() {
        return leituraSensorRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public LeituraSensorResponse buscarPorId(Long id) {
        LeituraSensor leitura = buscarEntidadePorId(id);
        return toResponse(leitura);
    }

    public List<LeituraSensorResponse> buscarPorSensor(Long sensorId) {
        return leituraSensorRepository.findBySensorId(sensorId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void deletar(Long id) {
        LeituraSensor leitura = buscarEntidadePorId(id);
        leituraSensorRepository.delete(leitura);
    }

    public LeituraSensor buscarEntidadePorId(Long id) {
        return leituraSensorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leitura de sensor não encontrada com o ID: " + id));
    }

    private LeituraSensorResponse toResponse(LeituraSensor leitura) {
        LeituraSensorResponse response = new LeituraSensorResponse();

        response.setId(leitura.getId());
        response.setTemperatura(leitura.getTemperatura());
        response.setUmidade(leitura.getUmidade());
        response.setNivelAgua(leitura.getNivelAgua());
        response.setChuvaMm(leitura.getChuvaMm());
        response.setQualidadeAr(leitura.getQualidadeAr());
        response.setFumacaDetectada(leitura.getFumacaDetectada());
        response.setDataLeitura(leitura.getDataLeitura());

        if (leitura.getSensor() != null) {
            response.setSensorId(leitura.getSensor().getId());
            response.setNomeSensor(leitura.getSensor().getNome());
            response.setCodigoSensor(leitura.getSensor().getCodigoIdentificacao());

            if (leitura.getSensor().getRegiaoMonitorada() != null) {
                response.setRegiaoMonitoradaId(leitura.getSensor().getRegiaoMonitorada().getId());
                response.setNomeRegiao(leitura.getSensor().getRegiaoMonitorada().getNome());
            }
        }

        response.add(linkTo(methodOn(LeituraSensorController.class)
                .buscarPorId(leitura.getId())).withSelfRel());

        response.add(linkTo(methodOn(LeituraSensorController.class)
                .listarTodos()).withRel("todas-leituras"));

        if (leitura.getSensor() != null) {
            response.add(linkTo(methodOn(LeituraSensorController.class)
                    .buscarPorSensor(leitura.getSensor().getId())).withRel("leituras-do-sensor"));
        }

        return response;
    }
}