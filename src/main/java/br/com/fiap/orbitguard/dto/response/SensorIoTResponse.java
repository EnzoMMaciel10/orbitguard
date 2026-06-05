package br.com.fiap.orbitguard.dto.response;

import br.com.fiap.orbitguard.enums.TipoSensor;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

public class SensorIoTResponse extends RepresentationModel<SensorIoTResponse> {

    private Long id;
    private String nome;
    private String codigoIdentificacao;
    private TipoSensor tipoSensor;
    private String localInstalacao;
    private Boolean ativo;
    private LocalDateTime dataInstalacao;
    private Long regiaoMonitoradaId;
    private String nomeRegiao;

    public SensorIoTResponse() {
    }

    public Long getId() {
        return id;
    }

    public SensorIoTResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getNome() {
        return nome;
    }

    public SensorIoTResponse setNome(String nome) {
        this.nome = nome;
        return this;
    }

    public String getCodigoIdentificacao() {
        return codigoIdentificacao;
    }

    public SensorIoTResponse setCodigoIdentificacao(String codigoIdentificacao) {
        this.codigoIdentificacao = codigoIdentificacao;
        return this;
    }

    public TipoSensor getTipoSensor() {
        return tipoSensor;
    }

    public SensorIoTResponse setTipoSensor(TipoSensor tipoSensor) {
        this.tipoSensor = tipoSensor;
        return this;
    }

    public String getLocalInstalacao() {
        return localInstalacao;
    }

    public SensorIoTResponse setLocalInstalacao(String localInstalacao) {
        this.localInstalacao = localInstalacao;
        return this;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public SensorIoTResponse setAtivo(Boolean ativo) {
        this.ativo = ativo;
        return this;
    }

    public LocalDateTime getDataInstalacao() {
        return dataInstalacao;
    }

    public SensorIoTResponse setDataInstalacao(LocalDateTime dataInstalacao) {
        this.dataInstalacao = dataInstalacao;
        return this;
    }

    public Long getRegiaoMonitoradaId() {
        return regiaoMonitoradaId;
    }

    public SensorIoTResponse setRegiaoMonitoradaId(Long regiaoMonitoradaId) {
        this.regiaoMonitoradaId = regiaoMonitoradaId;
        return this;
    }

    public String getNomeRegiao() {
        return nomeRegiao;
    }

    public SensorIoTResponse setNomeRegiao(String nomeRegiao) {
        this.nomeRegiao = nomeRegiao;
        return this;
    }
}