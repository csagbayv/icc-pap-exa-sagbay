package edu.ups.pap.exa;

public final class RegistroCorreo implements Registro {
    private final Registro siguiente;

    public RegistroCorreo(Registro siguiente) {
        this.siguiente = siguiente;

    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */
    @Override
    public boolean registrar(Solicitud solicitud) {
        if (solicitud == null) {
            return false;
        }
        if (solicitud.correo() == null) {
            return false;

        }
        String correo = solicitud.correo();
        if (!correo.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            return false;
        }
        String dominio = correo.substring(correo.lastIndexOf("@") + 1).toLowerCase();
        if (!ConfiguracionRegistro.obtenerInstancia().dominiosPermitidos().contains(dominio)) {
            return false;
        }

        return siguiente.registrar(solicitud);
    }
}
