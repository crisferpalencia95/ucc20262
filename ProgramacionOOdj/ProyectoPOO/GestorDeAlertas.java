package ProgramacionOOdj.ProyectoPOO;

public class GestorDeAlertas {
    private String registroEventos[];

    public GestorDeAlertas() {
        registroEventos = new String[100];
    }

    public void registrarFallo(String mensaje) {
        for (int i = 0; i < registroEventos.length; i++) {
            if (registroEventos[i] == null) {
                registroEventos[i] = mensaje;
                System.out.println("Fallo registrado: " + mensaje);
                break;
            }
        }
    }

    public void notificarMantenimiento(String mensaje) {
        System.out.println("Notificación de mantenimiento: " + mensaje);
    }

    public void registrarActividad(String mensaje) {
        for (int i = 0; i < registroEventos.length; i++) {
            if (registroEventos[i] == null) {
                registroEventos[i] = mensaje;
                System.out.println("Actividad registrada: " + mensaje);
                break;
            }
        }
    }

    public void generateAlert(String mensaje) {
        System.out.println("Alerta generada: " + mensaje);
    }
}
