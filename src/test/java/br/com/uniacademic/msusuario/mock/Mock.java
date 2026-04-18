package br.com.uniacademic.msusuario.mock;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginResponse;
import br.com.uniacademic.msusuario.controller.dto.auth.RefreshTokenRequest;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.controller.dto.role.VincularAcessosRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.model.Usuario;
import br.com.uniacademic.msusuario.model.enums.TipoUsuario;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Set;

public final class Mock {

    public static final Pageable PAGEABLE_MOCK = PageRequest.of(0, 10, Sort.by("matricula").ascending());

    public static final CreateRoleRequest CREATE_ROLE_REQUEST_MOCK = new CreateRoleRequest("ADMIN", "Administrador do sistema");
    public static final RoleResponse ROLE_RESPONSE_MOCK = new RoleResponse("90ba1407dfc3409887dfca863dd73c00", "ADMIN", "Administrador do sistema");
    public static final Role ROLE_MOCK = Role.with("90ba1407dfc3409887dfca863dd73c00", "ADMIN", "Administrador do sistema");
    public static final List<Role> ROLE_LIST_MOCK = List.of(ROLE_MOCK, ROLE_MOCK, ROLE_MOCK);
    public static final List<RoleResponse> ROLE_RESPONSE_LIST_MOCK = List.of(ROLE_RESPONSE_MOCK, ROLE_RESPONSE_MOCK, ROLE_RESPONSE_MOCK);

    public static VincularAcessosRequest VINCULAR_ACESSOS_REQUEST_MOCK = new VincularAcessosRequest(List.of("READ", "WRITE"));

    public static final Usuario USUARIO_MOCK = Usuario.novo("00000000", "senha-criptografada", "teste@gmail.com", "81999999999", "Usuario Teste", TipoUsuario.ADMINISTRADOR, Set.of(ROLE_MOCK));
    public static final UsuarioResponse USUARIO_RESPONSE_MOCK = new UsuarioResponse("8604c7ca8e424d3490bde52245e6f20b", "00000000", "usuario@gmail.com", "81999999999", "Usuario Teste");
    public static final CreateUsuarioRequest CREATE_USUARIO_REQUEST_MOCK = new CreateUsuarioRequest("12345678", "usuario@gmail.com", "81999999999", "USUARIO", TipoUsuario.ADMINISTRADOR, Set.of(new RoleRequest("ADMIN")));
    public static final Page<UsuarioResponse> PAGE_USUARIO_MOCK = new PageImpl<>(List.of(USUARIO_RESPONSE_MOCK), PAGEABLE_MOCK, 1);

    public static final CreateAcessoRequest CREATE_ACESSO_REQUEST_MOCK = new CreateAcessoRequest("READ", "Permissão de leitura");
    public static final Acesso ACESSO_MOCK = Acesso.with("542b35e4d62c405783e8330a76c838e9","READ", "Permissão de leitura");
    public static final AcessoResponse ACESSO_RESPONSE_MOCK = AcessoResponse.with(ACESSO_MOCK);
    public static final List<AcessoResponse> ACESSO_RESPONSE_LIST_MOCK = List.of(ACESSO_RESPONSE_MOCK, ACESSO_RESPONSE_MOCK);

    public static final AuthLoginRequest AUTH_LOGIN_REQUEST_MOCK = new AuthLoginRequest("00000000", "12345678");
    public static final AuthLoginResponse AUTH_LOGIN_RESPONSE_MOCK = new AuthLoginResponse("valid-access-token", "valid-refresh-token");
    public static final RefreshTokenRequest REFRESH_TOKEN_REQUEST_MOCK = new RefreshTokenRequest("valid-refresh-token");

}
