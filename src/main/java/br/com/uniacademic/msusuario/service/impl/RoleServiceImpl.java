package br.com.uniacademic.msusuario.service.impl;

import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.repository.RoleRepository;
import br.com.uniacademic.msusuario.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public RoleResponse buscarPorId(final String id) {
        return this.roleRepository.findById(id)
                .map(RoleResponse::with)
                .orElseThrow(() -> new RuntimeException("Role não encontrada")
        );
    }

    @Override
    public RoleResponse buscarPorRole(final String role) {
        return this.roleRepository.findByRole(role.toUpperCase())
                .map(RoleResponse::with)
                .orElseThrow(() -> new RuntimeException("Role não encontrada")
        );
    }

    @Override
    public List<RoleResponse> buscarTodos() {
        return this.roleRepository.findAll().stream()
                .map(RoleResponse::with)
                .toList();
    }

    @Override
    public RoleResponse criar(final CreateRoleRequest dto) {
        Role role = Role.novo(dto.role(), dto.descricao());
        return RoleResponse.with(this.roleRepository.save(role));
    }
}
