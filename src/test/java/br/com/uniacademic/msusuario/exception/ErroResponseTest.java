package br.com.uniacademic.msusuario.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ErroResponseTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void deveCriarErroResponseSemListaDeErros() {

        LocalDateTime now = LocalDateTime.now();

        ErroResponse erro =
                new ErroResponse(now, 400, "Erro de validação");

        assertNotNull(erro);
        assertEquals(400, erro.getStatus());
        assertEquals("Erro de validação", erro.getMensagem());
        assertNull(erro.getErros());
    }

    @Test
    void deveCriarErroResponseComListaDeErros() {

        LocalDateTime now = LocalDateTime.now();

        List<ErroResponse.ParametroInvalido> erros =
                List.of(
                        new ErroResponse.ParametroInvalido("email", "Email inválido"),
                        new ErroResponse.ParametroInvalido("nome", "Nome obrigatório")
                );

        ErroResponse erro =
                new ErroResponse(now, 400, "Erro de validação", erros);

        assertNotNull(erro);
        assertEquals(2, erro.getErros().size());
        assertEquals("email", erro.getErros().get(0).getCampo());
        assertEquals("Email inválido", erro.getErros().get(0).getMensagem());
    }


}