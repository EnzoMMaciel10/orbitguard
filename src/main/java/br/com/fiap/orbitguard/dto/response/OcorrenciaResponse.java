package br.com.fiap.orbitguard.dto.response;

import br.com.fiap.orbitguard.enums.StatusOcorrencia;
import br.com.fiap.orbitguard.enums.TipoOcorrencia;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

public class OcorrenciaResponse extends RepresentationModel<OcorrenciaResponse> {

    private Long id;
    private String titulo;
    private String descricao;
    private TipoOcorrencia tipoOcorrencia;
    private StatusOcorrencia statusOcorrencia;
    private LocalDateTime dataRegistro;
    private LocalDateTime dataAtualizacao;

    private Long usuarioId;
    private String nomeUsuario;

    private Long regiaoMonitoradaId;
    private String nomeRegiao;

    private Long alertaRiscoId;
    private String tituloAlerta;

    public OcorrenciaResponse() {
    }

    public OcorrenciaResponse(
            Long id,
            String titulo,
            String descricao,
            TipoOcorrencia tipoOcorrencia,
            StatusOcorrencia statusOcorrencia,
            LocalDateTime dataRegistro,
            LocalDateTime dataAtualizacao,
            Long usuarioId,
            String nomeUsuario,
            Long regiaoMonitoradaId,
            String nomeRegiao,
            Long alertaRiscoId,
            String tituloAlerta
    ) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.tipoOcorrencia = tipoOcorrencia;
        this.statusOcorrencia = statusOcorrencia;
        this.dataRegistro = dataRegistro;
        this.dataAtualizacao = dataAtualizacao;
        this.usuarioId = usuarioId;
        this.nomeUsuario = nomeUsuario;
        this.regiaoMonitoradaId = regiaoMonitoradaId;
        this.nomeRegiao = nomeRegiao;
        this.alertaRiscoId = alertaRiscoId;
        this.tituloAlerta = tituloAlerta;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoOcorrencia getTipoOcorrencia() {
        return tipoOcorrencia;
    }

    public StatusOcorrencia getStatusOcorrencia() {
        return statusOcorrencia;
    }

    public LocalDateTime getDataRegistro() {
        return dataRegistro;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public Long getRegiaoMonitoradaId() {
        return regiaoMonitoradaId;
    }

    public String getNomeRegiao() {
        return nomeRegiao;
    }

    public Long getAlertaRiscoId() {
        return alertaRiscoId;
    }

    public String getTituloAlerta() {
        return tituloAlerta;
    }
}