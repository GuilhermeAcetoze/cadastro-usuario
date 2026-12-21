package com.guilherme.cadastro_usuario.business;

import com.guilherme.cadastro_usuario.infrastructure.entitys.Usuario;
import com.guilherme.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import jakarta.persistence.metamodel.SingularAttribute;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.stereotype.Service;

import java.io.Serializable;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario(Usuario usuario) {
        repository.saveAndFlush(usuario); // salva e fecha o banco
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
                //CRIANDO EXCEÇAO PERSONALIZADA
                () -> new RuntimeException("Email não encontrado")
        );
    }

    public void deletarUsuarioPorEmail(String email) {
        repository.deleteByEmail(email);
    }

    public void atualizarUsuarioPorId(Integer id, Usuario usuario) {
        Usuario usuarioEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado"));
        //REGRA IMPORTANTE COM BUILDER!
            Usuario usuarioAtualizado = Usuario.builder()
                    //SE O EMAIL FOR DIFERENTE DE NULO, RETORNA O GETEMAIL, SE NAO, RETORNA O USUARIO ENTITY
                    .email(usuario.getEmail() != null ?
                            usuario.getEmail() : usuarioEntity.getEmail())
                    .nome(usuario.getNome() != null ?
                            usuario.getNome() : usuarioEntity.getNome())
                    .telefone(usuario.getTelefone() != null ?
                            usuario.getTelefone() : usuarioEntity.getTelefone())
                    .id(usuarioEntity.getId())
                    .build();

            repository.saveAndFlush(usuarioAtualizado);
    }
}
