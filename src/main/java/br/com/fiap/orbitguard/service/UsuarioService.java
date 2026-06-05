package br.com.fiap.orbitguard.service;

import br.com.fiap.orbitguard.controller.UsuarioController;
import br.com.fiap.orbitguard.dto.request.UsuarioRequest;
import br.com.fiap.orbitguard.dto.response.UsuarioResponse;
import br.com.fiap.orbitguard.entity.Usuario;
import br.com.fiap.orbitguard.enums.TipoUsuario;
import br.com.fiap.orbitguard.exception.BusinessException;
import br.com.fiap.orbitguard.exception.ResourceNotFoundException;
import br.com.fiap.orbitguard.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioResponse cadastrar(UsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new BusinessException("Já existe um usuário cadastrado com este e-mail.");
        }

        Usuario usuario = new Usuario();

        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(request.senha());
        usuario.setTipoUsuario(request.tipoUsuario());
        usuario.setTelefone(request.telefone());
        usuario.setAtivo(request.ativo());

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return toResponse(usuarioSalvo);
    }

    public List<UsuarioResponse> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public UsuarioResponse buscarPorId(Long id) {
        Usuario usuario = buscarEntidadePorId(id);
        return toResponse(usuario);
    }

    public UsuarioResponse buscarPorEmail(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com o e-mail: " + email));

        return toResponse(usuario);
    }

    public List<UsuarioResponse> buscarPorTipoUsuario(TipoUsuario tipoUsuario) {
        return usuarioRepository.findAll()
                .stream()
                .filter(usuario -> usuario.getTipoUsuario() == tipoUsuario)
                .map(this::toResponse)
                .toList();
    }

    public UsuarioResponse atualizar(Long id, UsuarioRequest request) {
        Usuario usuario = buscarEntidadePorId(id);

        if (!usuario.getEmail().equalsIgnoreCase(request.email())
                && usuarioRepository.existsByEmail(request.email())) {
            throw new BusinessException("Já existe outro usuário cadastrado com este e-mail.");
        }

        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setSenha(request.senha());
        usuario.setTipoUsuario(request.tipoUsuario());
        usuario.setTelefone(request.telefone());
        usuario.setAtivo(request.ativo());

        Usuario usuarioAtualizado = usuarioRepository.save(usuario);

        return toResponse(usuarioAtualizado);
    }

    public void deletar(Long id) {
        Usuario usuario = buscarEntidadePorId(id);
        usuarioRepository.delete(usuario);
    }

    public Usuario buscarEntidadePorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com o ID: " + id));
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        UsuarioResponse response = new UsuarioResponse();

        response.setId(usuario.getId());
        response.setNome(usuario.getNome());
        response.setEmail(usuario.getEmail());
        response.setTipoUsuario(usuario.getTipoUsuario());
        response.setTelefone(usuario.getTelefone());
        response.setAtivo(usuario.getAtivo());
        response.setDataCriacao(usuario.getDataCriacao());

        response.add(linkTo(methodOn(UsuarioController.class)
                .buscarPorId(usuario.getId())).withSelfRel());

        response.add(linkTo(methodOn(UsuarioController.class)
                .listarTodos()).withRel("todos-usuarios"));

        response.add(linkTo(methodOn(UsuarioController.class)
                .buscarPorEmail(usuario.getEmail())).withRel("buscar-por-email"));

        return response;
    }
}