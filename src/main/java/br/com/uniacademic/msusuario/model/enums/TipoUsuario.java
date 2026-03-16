package br.com.uniacademic.msusuario.model.enums;

import lombok.Getter;

@Getter
public enum TipoUsuario {

    ALUNO("Aluno", ""),
    PROFESSOR("Professor", ""),
    COORDENADOR("Coordenador", ""),
    ADMINISTRADOR("Administrador", "");

    private final String descricao;
    private final String roleId;

    TipoUsuario(String descricao, String roleId){
        this.descricao = descricao;
        this.roleId = roleId;
    }
}
