package ProgramacionOOdj.ProyectoPOO;

public class MainAscensor {
    public static void main(String[] args) {
        GestorDeAlertas gestorDeAlertas = new GestorDeAlertas();
        SistemaDeControl sistemaDeControl = new SistemaDeControl(1, gestorDeAlertas);

        // Simulación de solicitudes de ascensor desde diferentes pisos
        sistemaDeControl.recibirSolicitud(3);
        sistemaDeControl.recibirSolicitud(5);
        sistemaDeControl.recibirSolicitud(2);
        sistemaDeControl.recibirSolicitud(7);
    }
}
