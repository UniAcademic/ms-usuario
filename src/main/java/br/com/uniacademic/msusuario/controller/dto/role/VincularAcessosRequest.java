package br.com.uniacademic.msusuario.controller.dto.role;

import java.util.List;

public record VincularAcessosRequest(
        List<String> acessos
) {
}
