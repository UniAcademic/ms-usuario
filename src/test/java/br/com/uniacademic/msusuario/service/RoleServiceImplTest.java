package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.repository.AcessoRepository;
import br.com.uniacademic.msusuario.repository.RoleRepository;
import br.com.uniacademic.msusuario.service.impl.RoleServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static br.com.uniacademic.msusuario.mock.Mock.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RoleServiceImplTest {

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private AcessoRepository acessoRepository;

    @InjectMocks
    private RoleServiceImpl roleService;

    @Test
    void deveCriarRoleComSucesso() {

        Role roleNova =
                Role.novo("ADMIN", "descricao");

        when(this.roleRepository.save(any(Role.class)))
                .thenReturn(roleNova);

        RoleResponse response =
                this.roleService.criar(CREATE_ROLE_REQUEST_MOCK);

        verify(this.roleRepository).save(any(Role.class));

        assertThat(response).isNotNull();
        assertThat(response.role()).isEqualTo("ADMIN");
        assertThat(response.descricao()).isEqualTo("descricao");
    }

    @Test
    void deveBuscarRolePorRoleComSucesso() {
        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.of(ROLE_MOCK));

        RoleResponse response = this.roleService.buscarPorRole("ADMIN");

        verify(this.roleRepository, times(1)).findByRole(anyString());

        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(ROLE_RESPONSE_MOCK.id());
        assertThat(response.role()).isEqualTo(ROLE_RESPONSE_MOCK.role());
        assertThat(response.descricao()).isEqualTo(ROLE_RESPONSE_MOCK.descricao());
    }

    @Test
    void buscarRolePorRoleComErroRoleNaoEncontrada() {
        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> this.roleService.buscarPorRole("ADMIN"))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Role não encontrada");

        verify(this.roleRepository, times(1)).findByRole(anyString());
    }

    @Test
    void deveBuscarRolePorIdComSucesso() {
        when(this.roleRepository.findById(anyString()))
                .thenReturn(Optional.of(ROLE_MOCK));

        RoleResponse response = this.roleService.buscarPorId("90ba1407dfc3409887dfca863dd73c00");

        verify(this.roleRepository, times(1)).findById(anyString());

        assertThat(response).isNotNull();
        assertThat(response.id()).isEqualTo(ROLE_RESPONSE_MOCK.id());
        assertThat(response.role()).isEqualTo(ROLE_RESPONSE_MOCK.role());
        assertThat(response.descricao()).isEqualTo(ROLE_RESPONSE_MOCK.descricao());
    }

    @Test
    void buscarRolePorIdComErroRoleNaoEncontrada() {
        when(this.roleRepository.findById(anyString()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> this.roleService.buscarPorId("90ba1407dfc3409887dfca863dd73c00"))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Role não encontrada");

        verify(this.roleRepository, times(1)).findById(anyString());
    }

    @Test
    void deveVincularAcessosComSucesso() {
        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.of(ROLE_MOCK));
        when(this.acessoRepository.findByAcesso("READ"))
                .thenReturn(Optional.of(Acesso.with("f29a1700caa14050a4d165d66ef8d681","READ" ,"READ DESCRICAO")));
        when(this.acessoRepository.findByAcesso("WRITE"))
                .thenReturn(Optional.of(Acesso.with("4d5e841ede2a4099bc91fbdd6f58e131","WRITE" ,"WRITE DESCRICAO")));

        this.roleService.vincularAcessos("ADMIN", VINCULAR_ACESSOS_REQUEST_MOCK);

        verify(this.roleRepository, times(1)).findByRole(anyString());
        verify(this.acessoRepository, times(2)).findByAcesso(anyString());
    }

    @Test
    void vincularAcessosComErroRoleNaoEncontrada() {
        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> this.roleService.vincularAcessos("ADMIN", VINCULAR_ACESSOS_REQUEST_MOCK))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Role não encontrada");

        verify(this.roleRepository, times(1)).findByRole(anyString());
        verify(this.acessoRepository, never()).findByAcesso(anyString());
    }

    @Test
    void vincularAcessosComErroAcessoNaoEncontrada() {
        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.of(ROLE_MOCK));
        when(this.acessoRepository.findByAcesso("READ"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> this.roleService.vincularAcessos("ADMIN", VINCULAR_ACESSOS_REQUEST_MOCK))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Acesso não encontrado:" + "READ");

        verify(this.roleRepository, times(1)).findByRole(anyString());
        verify(this.acessoRepository, times(1)).findByAcesso(anyString());
    }

    @Test
    void deveDesvincularAcessosComSucesso() {
        Acesso read = Acesso.with("f29a1700caa14050a4d165d66ef8d681","READ" ,"READ DESCRICAO");
        Acesso write = Acesso.with("4d5e841ede2a4099bc91fbdd6f58e131","WRITE" ,"WRITE DESCRICAO");
        Role role = Role.with("90ba1407dfc3409887dfca863dd73c00", "ADMIN", "Administrador do sistema");
        role.adicionarAcessos(List.of(read, write));

        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.of(role));
        when(this.acessoRepository.findByAcesso("READ"))
                .thenReturn(Optional.of(read));
        when(this.acessoRepository.findByAcesso("WRITE"))
                .thenReturn(Optional.of(write));

        this.roleService.desvincularAcessos("ADMIN", VINCULAR_ACESSOS_REQUEST_MOCK);

        verify(this.roleRepository, times(1)).findByRole(anyString());
        verify(this.acessoRepository, times(2)).findByAcesso(anyString());
        verify(this.roleRepository, times(1)).save(role);
        assertThat(role.getAcessos()).isEmpty();
    }

    @Test
    void desvincularAcessosComErroRoleNaoEncontrada() {
        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> this.roleService.desvincularAcessos("ADMIN", VINCULAR_ACESSOS_REQUEST_MOCK))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Role não encontrada");

        verify(this.roleRepository, times(1)).findByRole(anyString());
        verify(this.acessoRepository, never()).findByAcesso(anyString());
    }

    @Test
    void desvincularAcessosComErroAcessoNaoEncontrada() {
        when(this.roleRepository.findByRole(anyString()))
                .thenReturn(Optional.of(ROLE_MOCK));
        when(this.acessoRepository.findByAcesso("READ"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> this.roleService.desvincularAcessos("ADMIN", VINCULAR_ACESSOS_REQUEST_MOCK))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Acesso não encontrado:" + "READ");

        verify(this.roleRepository, times(1)).findByRole(anyString());
        verify(this.acessoRepository, times(1)).findByAcesso(anyString());
    }

    @Test
    void deveAtualizarRoleComSucesso() {

        String id = "1";

        AtualizarRoleRequest request =
                new AtualizarRoleRequest(
                        "ADMIN_ATUALIZADO",
                        "Nova descrição"
                );

        when(roleRepository.findById(id))
                .thenReturn(Optional.of(ROLE_MOCK));

        when(roleRepository.save(any(Role.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RoleResponse response =
                roleService.atualizarRole(id, request);

        verify(roleRepository).findById(id);
        verify(roleRepository).save(any(Role.class));

        assertThat(response.role()).isEqualTo("ADMIN_ATUALIZADO");
        assertThat(response.descricao()).isEqualTo("Nova descrição");
    }

    @Test
    void deveBuscarRolesComAcessosComSucesso() {

        Role role = Role.novo("ADMIN", "Administrador");
        role.setAcessos(new HashSet<>());

        when(roleRepository.buscarRolesComAcessos())
                .thenReturn(List.of(role));

        List<RoleResponse> response =
                roleService.buscarRolesAcessos();

        assertThat(response).isNotNull();
        assertThat(response).hasSize(1);
        assertThat(response.get(0).role()).isEqualTo("ADMIN");
        assertThat(response.get(0).descricao()).isEqualTo("Administrador");

        verify(roleRepository, times(1))
                .buscarRolesComAcessos();
    }
}
