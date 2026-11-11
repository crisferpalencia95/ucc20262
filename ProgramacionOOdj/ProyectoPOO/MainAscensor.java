package ProgramacionOOdj.ProyectoPOO;

public class MainAscensor {
    public static void main(String[] args) {
        Ascensor ascensor = new Ascensor(1, 5);
        GestorDeAlertas gestorDeAlertas = new GestorDeAlertas();
        SistemaDeControl sistemaDeControl = new SistemaDeControl(5, ascensor, gestorDeAlertas);
        sistemaDeControl.recibirSolicitud(5); // Simular una solicitud al piso 5
        sistemaDeControl.seleccionarPiso(5); // Simular la selección del piso 5
        sistemaDeControl.atenderSolicitud(5); // Simular la atención de la solicitud al piso 5
        sistemaDeControl.recibirSolicitud(3); // Simular otra solicitud al piso 3
        sistemaDeControl.atenderSolicitud(3); // Simular la atención de la solicitud al piso 3
        sistemaDeControl.recibirSolicitud(1); // Simular otra solicitud al piso 1
        sistemaDeControl.atenderSolicitud(1); // Simular la atención de la solicitud al piso 1
      
        System.out.println("Sistema de control del ascensor finalizado.");



    }
}
