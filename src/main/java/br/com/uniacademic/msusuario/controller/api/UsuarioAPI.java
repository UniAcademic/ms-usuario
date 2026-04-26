package br.com.uniacademic.msusuario.controller.api;

import br.com.uniacademic.msusuario.controller.dto.usuario.AtualizarUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.PageResponse;
import br.com.uniacademic.msusuario.controller.dto.usuario.CreateUsuarioRequest;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioFiltro;
import br.com.uniacademic.msusuario.controller.dto.usuario.UsuarioResponse;
import br.com.uniacademic.msusuario.model.Usuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Usuario", description = "Gerenciamento de usuarios do sistema")
@RequestMapping("/api/v1/usuarios")
public interface UsuarioAPI {

    @Operation(
            summary = "Criar usuário",
            description = "Cria um novo usuário no sistema",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Usuário criado com sucesso",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = UsuarioResponse.class)
                            )
                    )
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_USUARIO:CRIAR')")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<UsuarioResponse> criar(@RequestBody @Valid CreateUsuarioRequest request);


    @Operation(
            summary = "Buscar usuário por matrícula",
            description = "Retorna um usuário com base na matrícula informada",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Usuário encontrado com sucesso",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = UsuarioResponse.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Usuário não encontrado"
                    )
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_USUARIO:CONSULTAR')")
    @GetMapping(value = "/matricula/{matricula}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<UsuarioResponse> buscarPorMatricula(@PathVariable String matricula);

    @Operation(
            summary = "Listar todos os usuários",
            description = "Retorna a lista de todos os usuários cadastrados no sistema",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Lista de usuários retornada com sucesso",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = UsuarioResponse.class)
                            )
                    )
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_USUARIO:CONSULTAR')")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<PageResponse<UsuarioResponse>> buscarTodos(
            @ParameterObject UsuarioFiltro usuarioFiltro,
            @PageableDefault(size = 10, sort = "matricula", direction = Sort.Direction.ASC) Pageable pageable);

    @Operation(
            summary = "Buscar usuário por ID",
            description = "Retorna o usuário correspondente ao ID informado.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Usuário encontrado com sucesso",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = UsuarioResponse.class)
                            )
                    )
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_USUARIO:CONSULTAR')")
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<UsuarioResponse> buscarPorId(@PathVariable String id);


    @Operation(
            summary = "Atualizar usuário por ID",
            description = "Retorna o usuário Atualizado",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Usuário atualizado com sucesso",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = UsuarioResponse.class)
                            )
                    )
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_USUARIO:ATUALIZAR')")
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<UsuarioResponse> atualizar(@PathVariable String id, @RequestBody @Valid AtualizarUsuarioRequest dt);
}