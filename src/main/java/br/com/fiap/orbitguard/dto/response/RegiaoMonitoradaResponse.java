package br.com.fiap.orbitguard.dto.response;

import br.com.fiap.orbitguard.enums.TipoRisco;
import org.springframework.hateoas.RepresentationModel;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RegiaoMonitoradaResponse extends RepresentationModel<RegiaoMonitoradaResponse> {

    private Long id;
    private String nome;
    private String cidade;
    private String estado;
    private String bairro;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private TipoRisco tipoRiscoPrincipal;
    private String descricao;
    private Boolean ativa;
    private LocalDateTime dataCadastro;

    public RegiaoMonitoradaResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public TipoRisco getTipoRiscoPrincipal() {
        return tipoRiscoPrincipal;
    }

    public void setTipoRiscoPrincipal(TipoRisco tipoRiscoPrincipal) {
        this.tipoRiscoPrincipal = tipoRiscoPrincipal;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Boolean getAtiva() {
        return ativa;
    }

    public void setAtiva(Boolean ativa) {
        this.ativa = ativa;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}