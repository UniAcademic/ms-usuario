package br.com.uniacademic.msusuario.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AcessoTest {

    @Test
    void deveRetornarTrue_quandoIdsForemIguais() {

        Acesso acesso1 = Acesso.with(
                "1",
                "ADMIN",
                "Administrador"
        );

        Acesso acesso2 = Acesso.with(
                "1",
                "USER",
                "Usuário comum"
        );

        assertEquals(acesso1, acesso2);
    }

    @Test
    void deveRetornarFalse_quandoIdsForemDiferentes() {

        Acesso acesso1 = Acesso.with(
                "1",
                "ADMIN",
                "Administrador"
        );

        Acesso acesso2 = Acesso.with(
                "2",
                "ADMIN",
                "Administrador"
        );

        assertNotEquals(acesso1, acesso2);
    }

    @Test
    void deveRetornarFalse_quandoComparadoComNull() {

        Acesso acesso = Acesso.with(
                "1",
                "ADMIN",
                "Administrador"
        );

        assertNotEquals(null, acesso);
    }

    @Test
    void deveRetornarFalse_quandoTipoForDiferente() {

        Acesso acesso = Acesso.with(
                "1",
                "ADMIN",
                "Administrador"
        );

        String outroObjeto = "teste";

        assertNotEquals(acesso, outroObjeto);
    }
}