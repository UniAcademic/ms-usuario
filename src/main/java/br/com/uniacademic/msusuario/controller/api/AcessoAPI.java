package br.com.uniacademic.msusuario.controller.api;

import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoAtualizRequest;
import br.com.uniacademic.msusuario.controller.dto.PageResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.AcessoResponse;
import br.com.uniacademic.msusuario.controller.dto.acesso.CreateAcessoRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Acessos", description = "Gerenciamento de acessos do sistema.")
@RequestMapping("/api/v1/acessos")
public interface AcessoAPI {

    @Operation(summary = "Criar novo acesso.", description = "Cria um novo acesso no sistema.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Acesso criado com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcessoResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ACESSO:CRIAR')")
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<AcessoResponse> criar(@RequestBody @Valid CreateAcessoRequest request);

    @Operation(summary = "Busca todos os acessos.", description = "Busca todos os acessos do sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcessoResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ACESSO:CONSULTAR')")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<PageResponse<AcessoResponse>> buscarTodos(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable
    );

    @Operation(summary = "Busca acesso por id.", description = "Busca um acesso por id no sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcessoResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ACESSO:CONSULTAR')")
    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<AcessoResponse> buscarPorId(@PathVariable String id);

    @Operation(summary = "Busca acesso por string de acesso.", description = "Busca um acesso por string de acesso no sistema.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcessoResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ACESSO:CONSULTAR')")
    @GetMapping(value = "/acesso/{acesso}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<AcessoResponse> buscarPorAcesso(@PathVariable String acesso);


    @Operation(summary = "Atualizar acesso", description = "atualizar tanto acesso quando a descricao do acesso",
            responses = {
                    @ApiResponse(responseCode = "200", description = "atualizacao realizada com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = AcessoResponse.class)))
            }
    )
    @PreAuthorize("hasAuthority('SCOPE_ACESSO:ATUZALIZAR')")
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<AcessoResponse> atualizarAcesso( @PathVariable String id, @RequestBody @Valid AcessoAtualizRequest request);
}
