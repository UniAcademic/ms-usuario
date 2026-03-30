package br.com.uniacademic.msusuario.controller.dto;

public record AuthLoginInput(
        String matricula,
        String senha
) {
    public static AuthLoginInput with(final String username,final String senha){
        return new AuthLoginInput(username, senha);
    }
}
