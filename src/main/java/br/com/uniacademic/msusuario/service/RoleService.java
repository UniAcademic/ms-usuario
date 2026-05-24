package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.controller.dto.role.VincularDesvincularAcessosRequest;

import java.util.List;

public interface RoleService {

    RoleResponse buscarPorId(String id);
    RoleResponse buscarPorRole(String role);
    RoleResponse criar(CreateRoleRequest dto);
    void vincularAcessos(String role, VincularDesvincularAcessosRequest dto);
    void desvincularAcessos(String role, VincularDesvincularAcessosRequest dto);

    RoleResponse atualizarRole(String id, AtualizarRoleRequest request);
    List<RoleResponse> buscarRolesAcessos();

}
