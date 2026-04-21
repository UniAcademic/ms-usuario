package br.com.uniacademic.msusuario.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;

import java.nio.file.AccessDeniedException;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setup() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    void deveRetornar404QuandoRecursoNaoEncontrado() {
        RecursoNaoEncontradoException ex =
                new RecursoNaoEncontradoException("Não encontrado");

        ResponseEntity<ErroResponse> response =
                handler.handleNotFound(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(404, response.getBody().getStatus());
        assertEquals("Não encontrado", response.getBody().getMensagem());
    }

    @Test
    void deveRetornar500ParaErroGenerico() {
        Exception ex = new Exception("erro");

        ResponseEntity<ErroResponse> response =
                handler.handleGeral(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(500, response.getBody().getStatus());
        assertEquals("Erro Interno do servidor.", response.getBody().getMensagem());
    }

    @Test
    void deveRetornar401QuandoTokenInvalido() {
        TokenInvalidoException ex =
                new TokenInvalidoException("Token inválido");

        ResponseEntity<ErroResponse> response =
                handler.handleRefreshToken(ex);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals(401, response.getBody().getStatus());
        assertEquals("Token inválido", response.getBody().getMensagem());
    }

    @Test
    void deveRetornar400QuandoBadRequest() {
        BadRequestException ex =
                new BadRequestException("Dados inválidos");

        ResponseEntity<ErroResponse> response =
                handler.handleDadosInvalidoException(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("Dados inválidos", response.getBody().getMensagem());
    }

    @Test
    void deveRetornar403QuandoAccessDenied() {
        AuthorizationDeniedException ex =
                new AuthorizationDeniedException("Proibido");

        ResponseEntity<ErroResponse> response =
                handler.handleAuthorizationDeniedException(ex);

        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
        assertEquals(403, response.getBody().getStatus());
        assertEquals("Acesso proibido", response.getBody().getMensagem());
    }
}