package br.com.fiap.orbitguard.dto.response;

import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.TipoRisco;
import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HistoricoRiscoResponse extends RepresentationModel<HistoricoRiscoResponse> {

    private Long regiaoMonitoradaId;
    private String nomeRegiao;
    private Long fonteEspacialId;
    private String nomeFonteEspacial;
    private LocalDateTime dataHoraCalculo;
    private TipoRisco tipoRisco;
    private NivelRisco nivelRisco;
    private BigDecimal scoreRisco;
    private BigDecimal temperatura;
    private BigDecimal umidade;
    private BigDecimal chuvaMm;
    private BigDecimal nivelAgua;
    private Boolean focoIncendioDetectado;
    private String recomendacao;

    public HistoricoRiscoResponse() {
    }

    public HistoricoRiscoResponse(
            Long regiaoMonitoradaId,
            String nomeRegiao,
            Long fonteEspacialId,
            String nomeFonteEspacial,
            LocalDateTime dataHoraCalculo,
            TipoRisco tipoRisco,
            NivelRisco nivelRisco,
            BigDecimal scoreRisco,
            BigDecimal temperatura,
            BigDecimal umidade,
            BigDecimal chuvaMm,
            BigDecimal nivelAgua,
            Boolean focoIncendioDetectado,
            String recomendacao
    ) {
        this.regiaoMonitoradaId = regiaoMonitoradaId;
        this.nomeRegiao = nomeRegiao;
        this.fonteEspacialId = fonteEspacialId;
        this.nomeFonteEspacial = nomeFonteEspacial;
        this.dataHoraCalculo = dataHoraCalculo;
        this.tipoRisco = tipoRisco;
        this.nivelRisco = nivelRisco;
        this.scoreRisco = scoreRisco;
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.chuvaMm = chuvaMm;
        this.nivelAgua = nivelAgua;
        this.focoIncendioDetectado = focoIncendioDetectado;
        this.recomendacao = recomendacao;
    }

    public Long getRegiaoMonitoradaId() {
        return regiaoMonitoradaId;
    }

    public String getNomeRegiao() {
        return nomeRegiao;
    }

    public Long getFonteEspacialId() {
        return fonteEspacialId;
    }

    public String getNomeFonteEspacial() {
        return nomeFonteEspacial;
    }

    public LocalDateTime getDataHoraCalculo() {
        return dataHoraCalculo;
    }

    public TipoRisco getTipoRisco() {
        return tipoRisco;
    }

    public NivelRisco getNivelRisco() {
        return nivelRisco;
    }

    public BigDecimal getScoreRisco() {
        return scoreRisco;
    }

    public BigDecimal getTemperatura() {
        return temperatura;
    }

    public BigDecimal getUmidade() {
        return umidade;
    }

    public BigDecimal getChuvaMm() {
        return chuvaMm;
    }

    public BigDecimal getNivelAgua() {
        return nivelAgua;
    }

    public Boolean getFocoIncendioDetectado() {
        return focoIncendioDetectado;
    }

    public String getRecomendacao() {
        return recomendacao;
    }
}