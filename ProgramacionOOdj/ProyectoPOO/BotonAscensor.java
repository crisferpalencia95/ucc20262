package ProgramacionOOdj.ProyectoPOO;

public class BotonAscensor extends Boton {
    private int pisoDestino;

    public BotonAscensor(int pisoDestino) {
        super();
        this.pisoDestino = pisoDestino;
    }

    public void presionar(){
        if(!funcionando) {
            System.out.println("El botón del ascensor para el piso " + pisoDestino + " está fallando y no puede ser presionado.");
            return;
        }
        iluminarBoton();
        emitirSonido();
        System.out.println("El botón del ascensor para el piso " + pisoDestino + " ha sido presionado.");
    }

    public int getPisoDestino() {
        return pisoDestino;
    }
}