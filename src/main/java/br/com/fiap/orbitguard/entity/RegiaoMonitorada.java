package br.com.fiap.orbitguard.entity;

import br.com.fiap.orbitguard.enums.TipoRisco;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_REGIAO_MONITORADA")
public class RegiaoMonitorada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_regiao")
    private Long id;

    @NotBlank
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @NotBlank
    @Column(name = "cidade", nullable = false, length = 80)
    private String cidade;

    @NotBlank
    @Column(name = "estado", nullable = false, length = 2)
    private String estado;

    @Column(name = "bairro", length = 80)
    private String bairro;

    @Column(name = "latitude", precision = 10, scale = 6)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 6)
    private BigDecimal longitude;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_risco_principal", nullable = false)
    private TipoRisco tipoRiscoPrincipal;

    @Column(name = "descricao", length = 500)
    private String descricao;

    @Column(name = "ativa", nullable = false)
    private Boolean ativa = true;

    @Column(name = "data_cadastro", nullable = false)
    private LocalDateTime dataCadastro;

    @PrePersist
    public void prePersist() {
        if (this.dataCadastro == null) {
            this.dataCadastro = LocalDateTime.now();
        }

        if (this.ativa == null) {
            this.ativa = true;
        }
    }

    public RegiaoMonitorada() {
    }

    public RegiaoMonitorada(Long id, String nome, String cidade, String estado, String bairro,
                            BigDecimal latitude, BigDecimal longitude, TipoRisco tipoRiscoPrincipal,
                            String descricao, Boolean ativa, LocalDateTime dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.estado = estado;
        this.bairro = bairro;
        this.latitude = latitude;
        this.longitude = longitude;
        this.tipoRiscoPrincipal = tipoRiscoPrincipal;
        this.descricao = descricao;
        this.ativa = ativa;
        this.dataCadastro = dataCadastro;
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