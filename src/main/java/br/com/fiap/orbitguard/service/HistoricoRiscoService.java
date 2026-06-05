package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.HistoricoRiscoController;
import br.com.fiap.orbitguard.dto.request.HistoricoRiscoRequest;
import br.com.fiap.orbitguard.dto.response.HistoricoRiscoResponse;
import br.com.fiap.orbitguard.entity.FonteEspacial;
import br.com.fiap.orbitguard.entity.HistoricoRisco;
import br.com.fiap.orbitguard.entity.HistoricoRiscoId;
import br.com.fiap.orbitguard.entity.RegiaoMonitorada;
import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.TipoRisco;
import br.com.fiap.orbitguard.exception.BusinessException;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.FonteEspacialRepository;
import br.com.fiap.orbitguard.repository.HistoricoRiscoRepository;
import br.com.fiap.orbitguard.repository.RegiaoMonitoradaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class HistoricoRiscoService {

    private final HistoricoRiscoRepository historicoRiscoRepository;
    private final RegiaoMonitoradaRepository regiaoMonitoradaRepository;
    private final FonteEspacialRepository fonteEspacialRepository;

    public HistoricoRiscoService(
            HistoricoRiscoRepository historicoRiscoRepository,
            RegiaoMonitoradaRepository regiaoMonitoradaRepository,
            FonteEspacialRepository fonteEspacialRepository
    ) {
        this.historicoRiscoRepository = historicoRiscoRepository;
        this.regiaoMonitoradaRepository = regiaoMonitoradaRepository;
        this.fonteEspacialRepository = fonteEspacialRepository;
    }

    public HistoricoRiscoResponse cadastrar(HistoricoRiscoRequest request) {
        RegiaoMonitorada regiaoMonitorada = buscarRegiaoPorId(request.regiaoMonitoradaId());
        FonteEspacial fonteEspacial = buscarFonteEspacialOpcional(request.fonteEspacialId());

        LocalDateTime dataHoraCalculo;

        if (request.dataHoraCalculo() != null) {
            dataHoraCalculo = request.dataHoraCalculo();
        } else {
            dataHoraCalculo = LocalDateTime.now();
        }

        HistoricoRiscoId id = new HistoricoRiscoId(
                regiaoMonitorada.getId(),
                dataHoraCalculo
        );

        if (historicoRiscoRepository.existsById(id)) {
            throw new BusinessException("Já existe histórico de risco para esta região nesta data e hora de cálculo");
        }

        HistoricoRisco historicoRisco = HistoricoRisco.builder()
                .id(id)
                .regiaoMonitorada(regiaoMonitorada)
                .fonteEspacial(fonteEspacial)
                .tipoRisco(request.tipoRisco())
                .nivelRisco(request.nivelRisco())
                .scoreRisco(request.scoreRisco())
                .temperatura(request.temperatura())
                .umidade(request.umidade())
                .chuvaMm(request.chuvaMm())
                .nivelAgua(request.nivelAgua())
                .focoIncendioDetectado(request.focoIncendioDetectado())
                .recomendacao(request.recomendacao())
                .build();

        HistoricoRisco historicoSalvo = historicoRiscoRepository.save(historicoRisco);

        return toResponse(historicoSalvo);
    }

    public List<HistoricoRiscoResponse> listarTodos() {
        return historicoRiscoRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<HistoricoRiscoResponse> buscarPorRegiao(Long regiaoId) {
        return historicoRiscoRepository.buscarPorRegiaoId(regiaoId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<HistoricoRiscoResponse> buscarPorTipo(TipoRisco tipoRisco) {
        return historicoRiscoRepository.buscarPorTipoRisco(tipoRisco)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<HistoricoRiscoResponse> buscarPorNivel(NivelRisco nivelRisco) {
        return historicoRiscoRepository.buscarPorNivelRisco(nivelRisco)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void deletar(Long regiaoId, LocalDateTime dataHoraCalculo) {
        HistoricoRiscoId id = new HistoricoRiscoId(regiaoId, dataHoraCalculo);

        HistoricoRisco historicoRisco = historicoRiscoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Histórico de risco não encontrado para a região ID " + regiaoId + " na data/hora " + dataHoraCalculo
                ));

        historicoRiscoRepository.delete(historicoRisco);
    }

    private RegiaoMonitorada buscarRegiaoPorId(Long regiaoId) {
        return regiaoMonitoradaRepository.findById(regiaoId)
                .orElseThrow(() -> new ResourceNotFoundException("Região monitorada não encontrada com ID: " + regiaoId));
    }

    private FonteEspacial buscarFonteEspacialOpcional(Long fonteEspacialId) {
        if (fonteEspacialId == null) {
            return null;
        }

        return fonteEspacialRepository.findById(fonteEspacialId)
                .orElseThrow(() -> new ResourceNotFoundException("Fonte espacial não encontrada com ID: " + fonteEspacialId));
    }

    private HistoricoRiscoResponse toResponse(HistoricoRisco historicoRisco) {
        Long fonteEspacialId = null;
        String nomeFonteEspacial = null;

        if (historicoRisco.getFonteEspacial() != null) {
            fonteEspacialId = historicoRisco.getFonteEspacial().getId();
            nomeFonteEspacial = historicoRisco.getFonteEspacial().getNome();
        }

        HistoricoRiscoResponse response = new HistoricoRiscoResponse(
                historicoRisco.getRegiaoMonitorada().getId(),
                historicoRisco.getRegiaoMonitorada().getNome(),
                fonteEspacialId,
                nomeFonteEspacial,
                historicoRisco.getId().getDataHoraCalculo(),
                historicoRisco.getTipoRisco(),
                historicoRisco.getNivelRisco(),
                historicoRisco.getScoreRisco(),
                historicoRisco.getTemperatura(),
                historicoRisco.getUmidade(),
                historicoRisco.getChuvaMm(),
                historicoRisco.getNivelAgua(),
                historicoRisco.getFocoIncendioDetectado(),
                historicoRisco.getRecomendacao()
        );

        response.add(linkTo(methodOn(HistoricoRiscoController.class).listarTodos()).withRel("historicos-risco"));
        response.add(linkTo(methodOn(HistoricoRiscoController.class).buscarPorRegiao(historicoRisco.getRegiaoMonitorada().getId())).withRel("historicos-por-regiao"));
        response.add(linkTo(methodOn(HistoricoRiscoController.class).buscarPorTipo(historicoRisco.getTipoRisco())).withRel("historicos-por-tipo"));
        response.add(linkTo(methodOn(HistoricoRiscoController.class).buscarPorNivel(historicoRisco.getNivelRisco())).withRel("historicos-por-nivel"));

        return response;
    }
}