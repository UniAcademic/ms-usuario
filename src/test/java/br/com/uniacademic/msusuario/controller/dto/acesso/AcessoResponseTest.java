package br.com.uniacademic.msusuario.controller.dto.acesso;

import br.com.uniacademic.msusuario.model.Acesso;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class AcessoResponseTest {

    @Test
    void deveConverterAcessoParaAcessoResponse(){

        Acesso acesso = new Acesso();
        acesso.setId("1");
        acesso.setAcesso("ADMIN");
        acesso.setDescricao("acesso total");

        AcessoResponse response = AcessoResponse.with(acesso);

        assertEquals("1",response.id());
        assertEquals("ADMIN",response.acesso());
        assertEquals("acesso total",response.descricao());

    }

}
