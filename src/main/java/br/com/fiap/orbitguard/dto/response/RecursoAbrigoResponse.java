package br.com.fiap.orbitguard.dto.response;

import br.com.fiap.orbitguard.enums.TipoRecurso;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

public class RecursoAbrigoResponse extends RepresentationModel<RecursoAbrigoResponse> {

    private Long id;
    private TipoRecurso tipoRecurso;
    private String nome;
    private Integer quantidadeTotal;
    private Integer quantidadeDisponivel;
    private String unidadeMedida;
    private LocalDateTime dataAtualizacao;

    private Long abrigoId;
    private String nomeAbrigo;
    private Long regiaoMonitoradaId;
    private String nomeRegiao;

    public RecursoAbrigoResponse() {
    }

    public Long getId() {
        return id;
    }

    public RecursoAbrigoResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public TipoRecurso getTipoRecurso() {
        return tipoRecurso;
    }

    public RecursoAbrigoResponse setTipoRecurso(TipoRecurso tipoRecurso) {
        this.tipoRecurso = tipoRecurso;
        return this;
    }

    public String getNome() {
        return nome;
    }

    public RecursoAbrigoResponse setNome(String nome) {
        this.nome = nome;
        return this;
    }

    public Integer getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public RecursoAbrigoResponse setQuantidadeTotal(Integer quantidadeTotal) {
        this.quantidadeTotal = quantidadeTotal;
        return this;
    }

    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public RecursoAbrigoResponse setQuantidadeDisponivel(Integer quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
        return this;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public RecursoAbrigoResponse setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
        return this;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public RecursoAbrigoResponse setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
        return this;
    }

    public Long getAbrigoId() {
        return abrigoId;
    }

    public RecursoAbrigoResponse setAbrigoId(Long abrigoId) {
        this.abrigoId = abrigoId;
        return this;
    }

    public String getNomeAbrigo() {
        return nomeAbrigo;
    }

    public RecursoAbrigoResponse setNomeAbrigo(String nomeAbrigo) {
        this.nomeAbrigo = nomeAbrigo;
        return this;
    }

    public Long getRegiaoMonitoradaId() {
        return regiaoMonitoradaId;
    }

    public RecursoAbrigoResponse setRegiaoMonitoradaId(Long regiaoMonitoradaId) {
        this.regiaoMonitoradaId = regiaoMonitoradaId;
        return this;
    }

    public String getNomeRegiao() {
        return nomeRegiao;
    }

    public RecursoAbrigoResponse setNomeRegiao(String nomeRegiao) {
        this.nomeRegiao = nomeRegiao;
        return this;
    }
}