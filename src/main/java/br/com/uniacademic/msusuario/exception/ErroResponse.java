package br.com.uniacademic.msusuario.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "timesTamp", "status", "mensagem", "erros" })
public class ErroResponse {

    private LocalDateTime timesTamp;
    private int status;
    private String mensagem;
    private List<ParametroInvalido> erros;

    public ErroResponse(LocalDateTime timesTamp, int status, String mensagem) {
        this.timesTamp = timesTamp;
        this.status = status;
        this.mensagem = mensagem;
    }

    @Getter
    public static class ParametroInvalido{
        private String campo;
        private String mensagem;

        public ParametroInvalido(String campo, String mensagem) {
            this.campo = campo;
            this.mensagem = mensagem;
        }
    }
}
