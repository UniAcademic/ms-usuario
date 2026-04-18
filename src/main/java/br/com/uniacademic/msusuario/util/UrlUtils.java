package br.com.uniacademic.msusuario.util;

import org.springframework.http.HttpMethod;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import java.util.List;

public final class UrlUtils {

    private UrlUtils(){}

    public static final List<RequestMatcher> PUBLIC_ENDPOINTS = List.of(
            PathPatternRequestMatcher.withDefaults()
                    .matcher(HttpMethod.POST, "/api/v1/auth/**"),
            PathPatternRequestMatcher.withDefaults()
                    .matcher(HttpMethod.POST, "/api/v1/acessos/**"),
            PathPatternRequestMatcher.withDefaults()
                    .matcher(HttpMethod.GET, "/api/v1/acessos/**"),
            PathPatternRequestMatcher.withDefaults()
                    .matcher(HttpMethod.PATCH, "/api/v1/roles/**"),
            PathPatternRequestMatcher.withDefaults()
                    .matcher(HttpMethod.GET, "/api/v1/roles/**"),

            PathPatternRequestMatcher.withDefaults()
                    .matcher("/v3/api-docs/**"),
            PathPatternRequestMatcher.withDefaults()
                    .matcher("/swagger-ui/**"),
            PathPatternRequestMatcher.withDefaults()
                    .matcher("/swagger-ui.html")
    );
}
