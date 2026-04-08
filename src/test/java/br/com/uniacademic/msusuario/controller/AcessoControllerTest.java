package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import br.com.uniacademic.msusuario.service.AcessoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AcessoControllerTest {

    @Mock
    private AcessoService acessoService;

    @InjectMocks
    private AcessoController acessoController;

    @Test
    void deveCriarAcesso() {

        CreateAcessoRequest request =
                new CreateAcessoRequest("ADMIN","descricao aqui");

        AcessoResponse responseMock =
                new AcessoResponse("1", "ADMIN","descricao aqui");

        when(acessoService.criar(request))
                .thenReturn(responseMock);

        ResponseEntity<AcessoResponse> response =
                acessoController.criar(request);

        assertEquals(201, response.getStatusCode().value());
        assertEquals("ADMIN", response.getBody().acesso());

        verify(acessoService).criar(request);
    }

    @Test
    void deveBuscarTodos() {

        List<AcessoResponse> listaMock =
                List.of(new AcessoResponse("1", "ADMIN","descricao aqui"));

        when(acessoService.buscarTodos())
                .thenReturn(listaMock);

        ResponseEntity<List<AcessoResponse>> response =
                acessoController.buscarTodos();

        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());

        verify(acessoService).buscarTodos();
    }

    @Test
    void deveBuscarPorId() {

        AcessoResponse acessoMock =
                new AcessoResponse("1", "ADMIN","descricao aqui");

        when(acessoService.buscarPorId("1"))
                .thenReturn(acessoMock);

        ResponseEntity<AcessoResponse> response =
                acessoController.buscarPorId("1");

        assertEquals(200, response.getStatusCode().value());
        assertEquals("ADMIN", response.getBody().acesso());

        verify(acessoService).buscarPorId("1");
    }

    @Test
    void deveBuscarPorAcesso() {

        AcessoResponse acessoMock =
                new AcessoResponse("1", "ADMIN","descricao aqui");

        when(acessoService.buscarPorAcesso("ADMIN"))
                .thenReturn(acessoMock);

        ResponseEntity<AcessoResponse> response =
                acessoController.buscarPorAcesso("ADMIN");

        assertEquals(200, response.getStatusCode().value());
        assertEquals("ADMIN", response.getBody().acesso());

        verify(acessoService).buscarPorAcesso("ADMIN");
    }
}