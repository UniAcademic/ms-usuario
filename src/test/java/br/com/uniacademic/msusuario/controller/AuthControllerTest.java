package br.com.uniacademic.msusuario.controller;

import br.com.uniacademic.msusuario.config.TestsConfiguration;
import br.com.uniacademic.msusuario.service.impl.AuthLoginServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static br.com.uniacademic.msusuario.mock.Mock.*;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(
        controllers = AuthController.class
        //excludeAutoConfiguration = { SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class }
)
@Import(TestsConfiguration.class)
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private AuthLoginServiceImpl authLoginService;

    @Test
    void deveRealizarLoginComSucesso() throws Exception {
        when(this.authLoginService.login(AUTH_LOGIN_REQUEST_MOCK))
                .thenReturn(AUTH_LOGIN_RESPONSE_MOCK);

        this.mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(AUTH_LOGIN_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.access_token").value(AUTH_LOGIN_RESPONSE_MOCK.accessToken()))
                .andExpect(jsonPath("$.refresh_token").value(AUTH_LOGIN_RESPONSE_MOCK.refreshToken()));
    }

    @Test
    void deveRealizarRefreshComSucesso() throws Exception {
        when(this.authLoginService.refresh(REFRESH_TOKEN_REQUEST_MOCK))
                .thenReturn(AUTH_LOGIN_RESPONSE_MOCK);

        this.mockMvc.perform(post("/api/v1/auth/refresh")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(REFRESH_TOKEN_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.access_token").value("valid-access-token"))
                .andExpect(jsonPath("$.refresh_token").value("valid-refresh-token"));
    }

    @Test
    void deveRealizarLogOutComSucesso() throws Exception {
        this.mockMvc.perform(post("/api/v1/auth/logout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(this.objectMapper.writeValueAsString(REFRESH_TOKEN_REQUEST_MOCK)))
                .andDo(print())
                .andExpect(status().isNoContent());
    }
}
