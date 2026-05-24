package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.controller.api.RoleAPI;
import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.controller.dto.role.VincularDesvincularAcessosRequest;
import br.com.uniacademic.msusuario.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class RoleController implements RoleAPI {

    private final RoleService roleService;

    @Override
    public ResponseEntity<RoleResponse> criar(final CreateRoleRequest request) {
        RoleResponse response = this.roleService.criar(request);
        return ResponseEntity.created(URI.create("/api/v1/roles/" + response.id()))
                .body(response);
    }

    @Override
    public ResponseEntity<List<RoleResponse>> buscarTodos() {
        List<RoleResponse> response = this.roleService.buscarRolesAcessos();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RoleResponse> buscarPorId(final String id) {
        RoleResponse response = this.roleService.buscarPorId(id);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RoleResponse> buscarPorRole(final String role) {
        RoleResponse response = this.roleService.buscarPorRole(role);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> vincularAcesso(final String role, final VincularDesvincularAcessosRequest request) {
        this.roleService.vincularAcessos(role, request);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> desvincularAcessos(final String role, final VincularDesvincularAcessosRequest request) {
        this.roleService.desvincularAcessos(role, request);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<RoleResponse> atualizarRole(final String id, final AtualizarRoleRequest request){
        RoleResponse response = this.roleService.atualizarRole(id, request);
        return ResponseEntity.ok(response);
    }
}
