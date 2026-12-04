package edu.ups.pap.exa;

public final class RegistroBase implements Registro {

    public RegistroBase() {
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        if (solicitud == null) {
            return false;
        }
        if(solicitud.codigo()!=null){
            return false;
        }

        return !solicitud.codigo().isBlank();
    }
}
