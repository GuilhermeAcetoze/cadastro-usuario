package com.guilherme.cadastro_usuario.infrastructure.repository;

import com.guilherme.cadastro_usuario.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.beans.Transient;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    //O OPTIONAL ME OBRIGA A CRIAR UMA EXCEÇAO CASO O EMAIL NAO EXISTA
    Optional<Usuario> findByEmail(String email);

    @Transactional //SE DER QUALQUER ERRO, NAO PODE DELETAR A INFO. IMPORTANTE!
    void deleteByEmail(String email);
}
