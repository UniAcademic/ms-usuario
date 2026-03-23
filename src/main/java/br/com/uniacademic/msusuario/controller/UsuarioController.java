package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.UsuarioAPI;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UsuarioController implements UsuarioAPI {

    private final UsuarioService usuarioService;

    @PostMapping
    public UsuarioResponse criar(@RequestBody CreateUsuarioRequest request) {
        return usuarioService.criar(request);
    }

    @GetMapping("/{matricula}")
    public UsuarioResponse buscarPorMatricula(@PathVariable String matricula) {
        return usuarioService.buscarPorMatricula(matricula);
    }

    @GetMapping
    public List<UsuarioResponse> buscarTodos() {
        return usuarioService.buscarTodos();
    }
}