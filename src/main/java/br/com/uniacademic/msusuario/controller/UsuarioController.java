package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.UsuarioAPI;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UsuarioController implements UsuarioAPI {

    private final UsuarioService usuarioService;

    @Override
    public ResponseEntity<UsuarioResponse> criar(@RequestBody CreateUsuarioRequest request) {
        UsuarioResponse respons = usuarioService.criar(request);
        return ResponseEntity.status(201).body(respons);
    }

    @GetMapping("/{matricula}")
    public ResponseEntity<UsuarioResponse> buscarPorMatricula(@PathVariable String matricula) {
       UsuarioResponse response = usuarioService.buscarPorMatricula(matricula);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity <List<UsuarioResponse>> buscarTodos() {
        List<UsuarioResponse> list = usuarioService.buscarTodos();
        return ResponseEntity.ok(list);
    }
}