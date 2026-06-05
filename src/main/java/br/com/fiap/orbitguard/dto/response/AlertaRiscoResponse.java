package br.com.fiap.orbitguard.dto.response;

import br.com.fiap.orbitguard.enums.NivelRisco;
import br.com.fiap.orbitguard.enums.StatusAlerta;
import br.com.fiap.orbitguard.enums.TipoRisco;
import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AlertaRiscoResponse extends RepresentationModel<AlertaRiscoResponse> {

    private Long id;
    private String titulo;
    private String descricao;
    private TipoRisco tipoRisco;
    private NivelRisco nivelRisco;
    private StatusAlerta statusAlerta;
    private BigDecimal scoreRisco;
    private String recomendacao;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    private Long regiaoMonitoradaId;
    private String nomeRegiao;
    private String cidadeRegiao;
    private String estadoRegiao;

    public AlertaRiscoResponse() {
    }

    public Long getId() {
        return id;
    }

    public AlertaRiscoResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getTitulo() {
        return titulo;
    }

    public AlertaRiscoResponse setTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }

    public String getDescricao() {
        return descricao;
    }

    public AlertaRiscoResponse setDescricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    public TipoRisco getTipoRisco() {
        return tipoRisco;
    }

    public AlertaRiscoResponse setTipoRisco(TipoRisco tipoRisco) {
        this.tipoRisco = tipoRisco;
        return this;
    }

    public NivelRisco getNivelRisco() {
        return nivelRisco;
    }

    public AlertaRiscoResponse setNivelRisco(NivelRisco nivelRisco) {
        this.nivelRisco = nivelRisco;
        return this;
    }

    public StatusAlerta getStatusAlerta() {
        return statusAlerta;
    }

    public AlertaRiscoResponse setStatusAlerta(StatusAlerta statusAlerta) {
        this.statusAlerta = statusAlerta;
        return this;
    }

    public BigDecimal getScoreRisco() {
        return scoreRisco;
    }

    public AlertaRiscoResponse setScoreRisco(BigDecimal scoreRisco) {
        this.scoreRisco = scoreRisco;
        return this;
    }

    public String getRecomendacao() {
        return recomendacao;
    }

    public AlertaRiscoResponse setRecomendacao(String recomendacao) {
        this.recomendacao = recomendacao;
        return this;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public AlertaRiscoResponse setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
        return this;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public AlertaRiscoResponse setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
        return this;
    }

    public Long getRegiaoMonitoradaId() {
        return regiaoMonitoradaId;
    }

    public AlertaRiscoResponse setRegiaoMonitoradaId(Long regiaoMonitoradaId) {
        this.regiaoMonitoradaId = regiaoMonitoradaId;
        return this;
    }

    public String getNomeRegiao() {
        return nomeRegiao;
    }

    public AlertaRiscoResponse setNomeRegiao(String nomeRegiao) {
        this.nomeRegiao = nomeRegiao;
        return this;
    }

    public String getCidadeRegiao() {
        return cidadeRegiao;
    }

    public AlertaRiscoResponse setCidadeRegiao(String cidadeRegiao) {
        this.cidadeRegiao = cidadeRegiao;
        return this;
    }

    public String getEstadoRegiao() {
        return estadoRegiao;
    }

    public AlertaRiscoResponse setEstadoRegiao(String estadoRegiao) {
        this.estadoRegiao = estadoRegiao;
        return this;
    }
}