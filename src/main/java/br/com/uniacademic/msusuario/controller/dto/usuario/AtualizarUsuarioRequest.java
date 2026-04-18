package br.com.uniacademic.msusuario.controller.dto.usuario;


public record AtualizarUsuarioRequest(
        String email,
        String celular,
        String nome
) {
}