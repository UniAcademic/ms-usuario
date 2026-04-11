package br.com.uniacademic.msusuario.mock;

import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.controller.dto.role.VincularAcessosRequest;
import br.com.uniacademic.msusuario.model.Role;

import java.util.List;

public final class Mock {

    public static final CreateRoleRequest CREATE_ROLE_REQUEST_MOCK = new CreateRoleRequest("ADMIN", "Administrador do sistema");
    public static final RoleResponse ROLE_RESPONSE_MOCK = new RoleResponse("90ba1407dfc3409887dfca863dd73c00", "ADMIN", "Administrador do sistema");
    public static final Role ROLE_MOCK = Role.with("90ba1407dfc3409887dfca863dd73c00", "ADMIN", "Administrador do sistema");
    public static final List<Role> ROLE_LIST_MOCK = List.of(ROLE_MOCK, ROLE_MOCK, ROLE_MOCK);
    public static final List<RoleResponse> ROLE_RESPONSE_LIST_MOCK = List.of(ROLE_RESPONSE_MOCK, ROLE_RESPONSE_MOCK, ROLE_RESPONSE_MOCK);

    public static VincularAcessosRequest VINCULAR_ACESSOS_REQUEST_MOCK = new VincularAcessosRequest(List.of("READ", "WRITE"));
}
