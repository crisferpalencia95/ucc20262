package ProgramacionOOdj.ProyectoPOO;

public class MainAscensor {
    public static void main(String[] args) {
        GestorDeAlertas gestorDeAlertas = new GestorDeAlertas();
        SistemaDeControl sistemaDeControl = new SistemaDeControl(1, gestorDeAlertas);

        // Simulación de solicitudes de ascensor desde diferentes pisos
        sistemaDeControl.recibirSolicitud(7);

        System.out.println("---Nueva Solicitud----");

        sistemaDeControl.solicitarAscensorDesdePiso(7,1);
        sistemaDeControl.recibirSolicitud(1);
    }
}
