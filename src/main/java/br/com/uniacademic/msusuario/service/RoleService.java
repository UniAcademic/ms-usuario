package br.com.uniacademic.msusuario.service;

import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.controller.dto.role.VincularAcessosRequest;

import java.util.List;

public interface RoleService {

    RoleResponse buscarPorId(String id);
    RoleResponse buscarPorRole(String role);
    List<RoleResponse> buscarTodos();
    RoleResponse criar(CreateRoleRequest dto);
    void vincularAcessos(String role, VincularAcessosRequest dto);

    RoleResponse atualizarRole(String id, AtualizarRoleRequest request);
    List<RoleResponse> buscarRolesAcessos();

}
