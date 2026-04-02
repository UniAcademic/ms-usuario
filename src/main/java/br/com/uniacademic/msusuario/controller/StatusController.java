package br.com.uniacademic.msusuario.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/status")
@Tag(name = "Status", description = "Verificação do estado da API")
public class StatusController {

    @GetMapping
    @Operation(
            summary = "Verificar status da API",
            description = "Retorna OK se a API estiver funcionando",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @PreAuthorize("hasAuthority('BUSCAR_CURSO')")
    public String status() {
        return "OK";
    }
}