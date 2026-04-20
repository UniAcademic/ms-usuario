package br.com.uniacademic.msusuario.controller.api;

import br.com.uniacademic.msusuario.controller.dto.role.AtualizarRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.CreateRoleRequest;
import br.com.uniacademic.msusuario.controller.dto.role.RoleResponse;
import br.com.uniacademic.msusuario.controller.dto.role.VincularAcessosRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Role", description = "Gerenciamento de roles do sistema")
@RequestMapping("/api/v1/roles")
public interface RoleAPI {

    @Operation(summary = "Criar nova role.", description = "Cria uma nova role no sistema.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Role criada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RoleResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ROLE:CRIAR')")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<RoleResponse> criar(@RequestBody @Valid CreateRoleRequest request);

    @Operation(summary = "Busca todas as roles.", description = "Busca todos as roles do sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RoleResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ROLE:CONSULTAR')")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<RoleResponse>> buscarTodos();

    @Operation(summary = "Busca todas as roles com os seus acessos", description = "Busca todas as roles com os seus acessos.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RoleResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ROLE:CONSULTAR')")
    @GetMapping(value = "/acessos",  produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<List<RoleResponse>> buscarRolesAcessos();

    @Operation(summary = "Busca role por id.", description = "Busca uma role por id no sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RoleResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ROLE:CONSULTAR')")
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<RoleResponse> buscarPorId(@PathVariable String id);

    @Operation(summary = "Busca role por string da role.", description = "Busca uma role por string da role no sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RoleResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ROLE:CONSULTAR')")
    @GetMapping(value = "/role/{role}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<RoleResponse> buscarPorRole(@PathVariable String role);

    @Operation(summary = "Busca role por string da role.", description = "Busca uma role por string da role no sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RoleResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ROLE:VINCULAR')")
    @PatchMapping("/{role}/acessos")
    ResponseEntity<Void> vincularAcesso(@PathVariable String role, @RequestBody @Valid VincularAcessosRequest acessos);

    @Operation(summary = "Atualiza uma role")
    @PreAuthorize("hasAuthority('SCOPE_ROLE:ATUZALIZAR')")
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<RoleResponse> atualizarRole(@PathVariable String id, @RequestBody @Valid AtualizarRoleRequest request);
}
