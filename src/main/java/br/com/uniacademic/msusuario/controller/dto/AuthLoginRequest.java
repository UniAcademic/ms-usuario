package br.com.uniacademic.msusuario.controller.dto;

public record AuthLoginRequest(
        String matricula,
        String senha
) {
    public static AuthLoginRequest with(final String username, final String senha){
        return new AuthLoginRequest(username, senha);
    }
}
