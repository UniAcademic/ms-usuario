package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.PageResponse;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.repository.AcessoRepository;
import br.com.uniacademic.msusuario.service.impl.AcessoServiceImpl;
import jakarta.validation.Valid;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class AcessoServiceImplTest {


    @Mock
    private AcessoRepository acessoRepository;

    @InjectMocks
    private AcessoServiceImpl acessoService;


    @Test
    void deveBuscarAcessoPorId() {

        String id = "1";

        Acesso acesso = Acesso.novo("ADMIN", "descricao");

        when(acessoRepository.findById(id))
                .thenReturn(Optional.of(acesso));

        AcessoResponse response =
                acessoService.buscarPorId(id);

        assertNotNull(response);
        assertEquals("ADMIN", response.acesso());

        verify(acessoRepository).findById(id);
    }
    @Test
    void deveLancarExcecaoQuandoNaoEncontrarAcessoPorId() {

        String id = "1";

        when(acessoRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                RecursoNaoEncontradoException.class,
                () -> acessoService.buscarPorId(id)
        );

        verify(acessoRepository).findById(id);
    }


    @Test
    void deveBuscarAcessoPorNome() {

        String acessoNome = "admin";

        Acesso acesso = Acesso.novo("ADMIN", "descricao");

        when(acessoRepository.findByAcesso("ADMIN"))
                .thenReturn(Optional.of(acesso));

        AcessoResponse response =
                acessoService.buscarPorAcesso(acessoNome);

        assertNotNull(response);
        assertEquals("ADMIN", response.acesso());

        verify(acessoRepository).findByAcesso("ADMIN");
    }

    @Test
    void deveBuscarAcessoPorNomeRecursoNaoEncontradoException() {
        when(acessoRepository.findByAcesso("ADMIN"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> acessoService.buscarPorAcesso("ADMIN"))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Acesso não encontrado");

        verify(acessoRepository).findByAcesso("ADMIN");
    }

    @Test
    void deveBuscarTodosAcessos() {

        Acesso acesso = Acesso.novo("ADMIN", "descricao aqui");

        Pageable pageable = PageRequest.of(0, 10, Sort.by("matricula").ascending());
        Page<Acesso> pageAcessos = new PageImpl<>(List.of(acesso), pageable, 1);
        when(acessoRepository.findAll(pageable))
                .thenReturn(pageAcessos);

        Page<AcessoResponse> response = acessoService.buscarTodos(pageable);
        PageResponse<AcessoResponse> pageResponse = PageResponse.of(response);

        assertNotNull(pageResponse);
        assertEquals(1, pageResponse.content().size());
        assertEquals(0, pageResponse.pageNumber());
        assertEquals(10, pageResponse.pageSize());
        assertEquals(1, pageResponse.totalElements());
        assertEquals(1, pageResponse.totalPages());

        verify(acessoRepository).findAll(any(Pageable.class));
    }

    @Test
    void deveCriarAcesso() {
        CreateAcessoRequest dto =
                new CreateAcessoRequest("ADMIN", "descricao aqui");

        Acesso acessoSalvo =
                Acesso.novo(dto.acesso(), dto.descricao());

        when(acessoRepository.save(any(Acesso.class)))
                .thenReturn(acessoSalvo);

        AcessoResponse response = acessoService.criar(dto);

        assertNotNull(response);
        assertEquals("ADMIN", response.acesso());
        assertEquals("descricao aqui", response.descricao());

        verify(acessoRepository).save(any(Acesso.class));
    }


    @Test
    void deveLancarExcecaoQuandoAtualizarAcessoNaoEncontrado() {

        String id = "1";

        AcessoAtualizRequest request =
                new AcessoAtualizRequest("ADMIN", "Testo aquii");

        when(acessoRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                acessoService.atualizarAccesso(id, request))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("acesso não encontrado");

        verify(acessoRepository).findById(id);
        verify(acessoRepository, never()).save(any());
    }

    @Test
    void deveAtualizarAcessoComSucesso() {

        String id = "1";

        Acesso acesso = Acesso.with(id, "ADMIN", "descricao antiga");

        AcessoAtualizRequest request =
                new AcessoAtualizRequest("descricao nova", "descricao nova");

        when(acessoRepository.findById(id))
                .thenReturn(Optional.of(acesso));

        when(acessoRepository.save(any(Acesso.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        AcessoResponse response =
                acessoService.atualizarAccesso(id, request);

        assertNotNull(response);
        assertEquals("descricao nova", response.descricao());
        assertEquals("descricao nova", response.acesso());

        verify(acessoRepository).findById(id);
        verify(acessoRepository).save(any(Acesso.class));
    }
}