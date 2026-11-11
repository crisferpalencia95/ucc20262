package ProgramacionOOdj.ProyectoPOO;

public class SistemaDeControl {
    private Ascensor ascensores;
    private Piso[] pisos;
    private GestorDeAlertas gestorDeAlertas;

    public SistemaDeControl(int cantidadPisos,Ascensor ascensores,GestorDeAlertas gestorDeAlertas) {
        pisos = new Piso[cantidadPisos];
        for (int i = 0; i < cantidadPisos; i++) {
            pisos[i] = new Piso(i + 1, cantidadPisos);
        }
        this.ascensores = ascensores;
        this.gestorDeAlertas = gestorDeAlertas;
    }

    public void recibirSolicitud(int pisoDestino) {
        BotonAscensor botonAscensor = new BotonAscensor(pisoDestino);
        botonAscensor.presionar();
        ascensores.detener();
    }

    public void atenderSolicitud(int pisoDestino) {
        ascensores.detener();
    }

    public void seleccionarPiso(int pisoDestino) {
        BotonAscensor botonAscensor = new BotonAscensor(pisoDestino);
        botonAscensor.presionar();
        ascensores.detener();
        System.out.println("El ascensor se detiene en el piso " + pisoDestino + ".");
    }
 
}
