package br.com.uniacademic.msusuario.controller.dto;

public record AuthLoginRequest(
        String matricula,
        String senha
) {
}
