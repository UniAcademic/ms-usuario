package br.com.uniacademic.msusuario.util;

import java.util.UUID;

public final class IdUtils {

    public static String gerarUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
