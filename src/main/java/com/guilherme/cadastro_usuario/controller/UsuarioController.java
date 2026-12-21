package com.guilherme.cadastro_usuario.controller;

import com.guilherme.cadastro_usuario.business.UsuarioService;
import com.guilherme.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor//CRIAR CONSTRUTOR COM LOMBOK
public class UsuarioController {

    //injetando dependencia da service usando lombok
    private final UsuarioService usuarioService;

    @PostMapping //gravar dados
    //NAO É ADEQUADO EXPOR A ENTITY DESSA FORMA PARA O USUARIO
    //MAIS ADEQUADO É USAR UM DTO - FAZER TRANSFERENCIA DE OBJETOS
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String email) {
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email) {
        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping //atualiza tudo
    public ResponseEntity<Void> atualizarUsuarioPorId(@RequestParam Integer id, @RequestBody Usuario usuario) {
        usuarioService.atualizarUsuarioPorId(id, usuario);
        return ResponseEntity.ok().build();
    }
}
