package br.com.uniacademic.msusuario.controller.api;

import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginRequest;
import br.com.uniacademic.msusuario.controller.dto.auth.AuthLoginResponse;
import br.com.uniacademic.msusuario.controller.dto.auth.RefreshTokenRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(name = "Authentication", description = "Authentication API")
@RequestMapping("/api/v1/auth")
public interface AuthAPI {

    @Operation(summary = "Realizar login na aplicação.", description = "Realiza login na aplicação.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Login realizado com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthLoginResponse.class)))
            }
    )
    @PostMapping(
            value = "/login",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    ResponseEntity<AuthLoginResponse> login(@RequestBody @Valid AuthLoginRequest request);

    @Operation(summary = "Realizar refresh login na aplicação.", description = "Realiza refresh login na aplicação.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Refresh login realizado com sucesso.",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthLoginResponse.class)))
            }
    )
    @PostMapping(
            value = "/refresh",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    ResponseEntity<AuthLoginResponse> refresh(@RequestBody @Valid RefreshTokenRequest request);

    //TODO: TESTAR ESSE ENDPOINT
    @Operation(summary = "Realizar logout na aplicação.", description = "Realiza logout aplicação.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Logout realizado com sucesso.")
            }
    )
    @PostMapping(
            value = "/logout",
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    ResponseEntity<Void> logout(@RequestBody @Valid RefreshTokenRequest request);
}
