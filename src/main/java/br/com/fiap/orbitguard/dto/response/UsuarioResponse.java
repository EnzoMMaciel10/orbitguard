package br.com.fiap.orbitguard.dto.response;

import br.com.fiap.orbitguard.enums.TipoUsuario;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDateTime;

public class UsuarioResponse extends RepresentationModel<UsuarioResponse> {

    private Long id;
    private String nome;
    private String email;
    private TipoUsuario tipoUsuario;
    private String telefone;
    private Boolean ativo;
    private LocalDateTime dataCriacao;

    public UsuarioResponse() {
    }

    public Long getId() {
        return id;
    }

    public UsuarioResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getNome() {
        return nome;
    }

    public UsuarioResponse setNome(String nome) {
        this.nome = nome;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public UsuarioResponse setEmail(String email) {
        this.email = email;
        return this;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public UsuarioResponse setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
        return this;
    }

    public String getTelefone() {
        return telefone;
    }

    public UsuarioResponse setTelefone(String telefone) {
        this.telefone = telefone;
        return this;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public UsuarioResponse setAtivo(Boolean ativo) {
        this.ativo = ativo;
        return this;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public UsuarioResponse setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
        return this;
    }
}