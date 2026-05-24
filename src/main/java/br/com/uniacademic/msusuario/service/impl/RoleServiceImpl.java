package br.com.uniacademic.msusuario.service.impl;

import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.exception.RecursoNaoEncontradoException;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.controller.dto.role.VincularDesvincularAcessosRequest;
import br.com.uniacademic.msusuario.model.Acesso;
import br.com.uniacademic.msusuario.model.Role;
import br.com.uniacademic.msusuario.repository.AcessoRepository;
import br.com.uniacademic.msusuario.repository.RoleRepository;
import br.com.uniacademic.msusuario.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final AcessoRepository acessoRepository;

    @Override
    public RoleResponse buscarPorId(final String id) {
        return this.roleRepository.findById(id)
                .map(RoleResponse::with)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Role não encontrada")
        );
    }

    @Override
    public RoleResponse buscarPorRole(final String role) {
        return this.roleRepository.findByRole(role.toUpperCase())
                .map(RoleResponse::with)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Role não encontrada")
        );
    }

    @Override
    public RoleResponse criar(final CreateRoleRequest dto) {
        Role role = Role.novo(dto.role().toUpperCase(), dto.descricao());
        return RoleResponse.with(this.roleRepository.save(role));
    }

    @Transactional
    @Override
    public void vincularAcessos(final String roleInput, VincularDesvincularAcessosRequest dto) {
        Role role = this.roleRepository.findByRole(roleInput.toUpperCase())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Role não encontrada"));
        List<Acesso> acessos = dto.acessos().stream()
                .map(acesso -> this.acessoRepository.findByAcesso(acesso.toUpperCase())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Acesso não encontrado:" + acesso)))
                .toList();

        role.adicionarAcessos(acessos);
        this.roleRepository.save(role);
    }

    @Transactional
    @Override
    public void desvincularAcessos(final String roleInput, VincularDesvincularAcessosRequest dto) {
        Role role = this.roleRepository.findByRole(roleInput.toUpperCase())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Role não encontrada"));
        List<Acesso> acessos = dto.acessos().stream()
                .map(acesso -> this.acessoRepository.findByAcesso(acesso.toUpperCase())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Acesso não encontrado:" + acesso)))
                .toList();

        role.removerAcessos(acessos);
        this.roleRepository.save(role);
    }

    @Override
    public RoleResponse atualizarRole(String id, AtualizarRoleRequest request) {
        Role role = this.roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        role.atualizaRole(
                request.role(),
                request.descricao()
        );

        role = roleRepository.save(role);

        return RoleResponse.with(role);
    }

    @Override
    public List<RoleResponse> buscarRolesAcessos() {
        return this.roleRepository.buscarRolesComAcessos()
                .stream()
                .map(RoleResponse::with)
                .toList();
    }

}
