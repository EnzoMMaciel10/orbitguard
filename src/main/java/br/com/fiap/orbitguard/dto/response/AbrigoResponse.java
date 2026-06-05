package br.com.fiap.orbitguard.dto.response;

import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

public class AbrigoResponse extends RepresentationModel<AbrigoResponse> {

    private Long id;
    private String nome;
    private String responsavel;
    private String telefone;
    private Integer capacidadeTotal;
    private Integer vagasDisponiveis;
    private Boolean ativo;

    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    private LocalDateTime dataCadastro;

    private Long regiaoMonitoradaId;
    private String nomeRegiao;
    private String cidadeRegiao;
    private String estadoRegiao;

    public AbrigoResponse() {
    }

    public Long getId() {
        return id;
    }

    public AbrigoResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getNome() {
        return nome;
    }

    public AbrigoResponse setNome(String nome) {
        this.nome = nome;
        return this;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public AbrigoResponse setResponsavel(String responsavel) {
        this.responsavel = responsavel;
        return this;
    }

    public String getTelefone() {
        return telefone;
    }

    public AbrigoResponse setTelefone(String telefone) {
        this.telefone = telefone;
        return this;
    }

    public Integer getCapacidadeTotal() {
        return capacidadeTotal;
    }

    public AbrigoResponse setCapacidadeTotal(Integer capacidadeTotal) {
        this.capacidadeTotal = capacidadeTotal;
        return this;
    }

    public Integer getVagasDisponiveis() {
        return vagasDisponiveis;
    }

    public AbrigoResponse setVagasDisponiveis(Integer vagasDisponiveis) {
        this.vagasDisponiveis = vagasDisponiveis;
        return this;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public AbrigoResponse setAtivo(Boolean ativo) {
        this.ativo = ativo;
        return this;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public AbrigoResponse setLogradouro(String logradouro) {
        this.logradouro = logradouro;
        return this;
    }

    public String getNumero() {
        return numero;
    }

    public AbrigoResponse setNumero(String numero) {
        this.numero = numero;
        return this;
    }

    public String getBairro() {
        return bairro;
    }

    public AbrigoResponse setBairro(String bairro) {
        this.bairro = bairro;
        return this;
    }

    public String getCidade() {
        return cidade;
    }

    public AbrigoResponse setCidade(String cidade) {
        this.cidade = cidade;
        return this;
    }

    public String getEstado() {
        return estado;
    }

    public AbrigoResponse setEstado(String estado) {
        this.estado = estado;
        return this;
    }

    public String getCep() {
        return cep;
    }

    public AbrigoResponse setCep(String cep) {
        this.cep = cep;
        return this;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public AbrigoResponse setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
        return this;
    }

    public Long getRegiaoMonitoradaId() {
        return regiaoMonitoradaId;
    }

    public AbrigoResponse setRegiaoMonitoradaId(Long regiaoMonitoradaId) {
        this.regiaoMonitoradaId = regiaoMonitoradaId;
        return this;
    }

    public String getNomeRegiao() {
        return nomeRegiao;
    }

    public AbrigoResponse setNomeRegiao(String nomeRegiao) {
        this.nomeRegiao = nomeRegiao;
        return this;
    }

    public String getCidadeRegiao() {
        return cidadeRegiao;
    }

    public AbrigoResponse setCidadeRegiao(String cidadeRegiao) {
        this.cidadeRegiao = cidadeRegiao;
        return this;
    }

    public String getEstadoRegiao() {
        return estadoRegiao;
    }

    public AbrigoResponse setEstadoRegiao(String estadoRegiao) {
        this.estadoRegiao = estadoRegiao;
        return this;
    }
}