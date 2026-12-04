package edu.ups.pap.exa;

import java.util.Set;

public final class ConfiguracionRegistro {
    private static final ConfiguracionRegistro cf = new ConfiguracionRegistro();
    private static final Set<String> dominiosPermitidos = Set.of("ups.edu.ec", "est.ups.edu.ec");

    public static ConfiguracionRegistro obtenerInstancia() {

        return cf;
    }

    private ConfiguracionRegistro() {

    }

    public Set<String> dominiosPermitidos() {

        return dominiosPermitidos;
    }
}
