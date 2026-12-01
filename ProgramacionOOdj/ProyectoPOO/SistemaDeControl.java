package ProgramacionOOdj.ProyectoPOO;

public class SistemaDeControl {
    private Ascensor ascensores;
    private Piso[] pisos = new Piso[10];
    private GestorDeAlertas gestorDeAlertas;

    public SistemaDeControl(int pisoactual, GestorDeAlertas gestorDeAlertas) {
        for (int i = 1; i < pisos.length; i++) {
            pisos[i] = new Piso(i + 1, pisos.length);
        }
        this.ascensores = new Ascensor(pisoactual, pisos.length);
        this.gestorDeAlertas = gestorDeAlertas;
    }

    public void recibirSolicitud(int piso) {
        if (piso < 1 || piso > pisos.length) {
            System.out.println("Piso inválido: " + piso);
            return;
        }
        System.out.println("Solicitud recibida para el piso: " + piso);
        ascensores.cerrarPuerta();
        ascensores.moverAscensor(piso);
    }

    public void solicitarAscensorDesdePiso(int piso, int direccion) {
        if (piso < 1 || piso > pisos.length) {
            System.out.println("Piso inválido: " + piso);
            return;
        }
        pisos[piso - 1].solicitarAscensor(direccion);
    }


}
