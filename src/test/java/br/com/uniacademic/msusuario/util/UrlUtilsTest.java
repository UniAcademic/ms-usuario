package br.com.uniacademic.msusuario.util;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;

import static org.junit.jupiter.api.Assertions.*;

class UrlUtilsTest {

    @Test
    void devePossuirEndpointsPublicosConfigurados() {

        assertNotNull(UrlUtils.PUBLIC_ENDPOINTS);
        assertFalse(UrlUtils.PUBLIC_ENDPOINTS.isEmpty());
    }

    @Test
    void devePermitirEndpointDeAuthPost() {

        MockHttpServletRequest request =
                new MockHttpServletRequest("POST", "/api/v1/auth/login");

        boolean match = UrlUtils.PUBLIC_ENDPOINTS.stream()
                .anyMatch(matcher -> matcher.matches(request));

        assertTrue(match);
    }

    @Test
    void devePermitirSwagger() {

        MockHttpServletRequest request =
                new MockHttpServletRequest("GET", "/swagger-ui/index.html");

        boolean match = UrlUtils.PUBLIC_ENDPOINTS.stream()
                .anyMatch(matcher -> matcher.matches(request));

        assertTrue(match);
    }

    @Test
    void naoDevePermitirEndpointPrivado() {

        MockHttpServletRequest request =
                new MockHttpServletRequest("GET", "/api/v1/admin");

        boolean match = UrlUtils.PUBLIC_ENDPOINTS.stream()
                .anyMatch(matcher -> matcher.matches(request));

        assertFalse(match);
    }
}