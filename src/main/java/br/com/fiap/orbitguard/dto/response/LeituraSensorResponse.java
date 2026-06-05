package br.com.fiap.orbitguard.dto.response;

import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class LeituraSensorResponse extends RepresentationModel<LeituraSensorResponse> {

    private Long id;
    private BigDecimal temperatura;
    private BigDecimal umidade;
    private BigDecimal nivelAgua;
    private BigDecimal chuvaMm;
    private BigDecimal qualidadeAr;
    private Boolean fumacaDetectada;
    private LocalDateTime dataLeitura;

    private Long sensorId;
    private String nomeSensor;
    private String codigoSensor;

    private Long regiaoMonitoradaId;
    private String nomeRegiao;

    public LeituraSensorResponse() {
    }

    public Long getId() {
        return id;
    }

    public LeituraSensorResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public BigDecimal getTemperatura() {
        return temperatura;
    }

    public LeituraSensorResponse setTemperatura(BigDecimal temperatura) {
        this.temperatura = temperatura;
        return this;
    }

    public BigDecimal getUmidade() {
        return umidade;
    }

    public LeituraSensorResponse setUmidade(BigDecimal umidade) {
        this.umidade = umidade;
        return this;
    }

    public BigDecimal getNivelAgua() {
        return nivelAgua;
    }

    public LeituraSensorResponse setNivelAgua(BigDecimal nivelAgua) {
        this.nivelAgua = nivelAgua;
        return this;
    }

    public BigDecimal getChuvaMm() {
        return chuvaMm;
    }

    public LeituraSensorResponse setChuvaMm(BigDecimal chuvaMm) {
        this.chuvaMm = chuvaMm;
        return this;
    }

    public BigDecimal getQualidadeAr() {
        return qualidadeAr;
    }

    public LeituraSensorResponse setQualidadeAr(BigDecimal qualidadeAr) {
        this.qualidadeAr = qualidadeAr;
        return this;
    }

    public Boolean getFumacaDetectada() {
        return fumacaDetectada;
    }

    public LeituraSensorResponse setFumacaDetectada(Boolean fumacaDetectada) {
        this.fumacaDetectada = fumacaDetectada;
        return this;
    }

    public LocalDateTime getDataLeitura() {
        return dataLeitura;
    }

    public LeituraSensorResponse setDataLeitura(LocalDateTime dataLeitura) {
        this.dataLeitura = dataLeitura;
        return this;
    }

    public Long getSensorId() {
        return sensorId;
    }

    public LeituraSensorResponse setSensorId(Long sensorId) {
        this.sensorId = sensorId;
        return this;
    }

    public String getNomeSensor() {
        return nomeSensor;
    }

    public LeituraSensorResponse setNomeSensor(String nomeSensor) {
        this.nomeSensor = nomeSensor;
        return this;
    }

    public String getCodigoSensor() {
        return codigoSensor;
    }

    public LeituraSensorResponse setCodigoSensor(String codigoSensor) {
        this.codigoSensor = codigoSensor;
        return this;
    }

    public Long getRegiaoMonitoradaId() {
        return regiaoMonitoradaId;
    }

    public LeituraSensorResponse setRegiaoMonitoradaId(Long regiaoMonitoradaId) {
        this.regiaoMonitoradaId = regiaoMonitoradaId;
        return this;
    }

    public String getNomeRegiao() {
        return nomeRegiao;
    }

    public LeituraSensorResponse setNomeRegiao(String nomeRegiao) {
        this.nomeRegiao = nomeRegiao;
        return this;
    }
}