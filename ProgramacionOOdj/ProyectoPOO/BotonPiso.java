package ProgramacionOOdj.ProyectoPOO;

public class BotonPiso extends Boton {
    private int piso;

    public BotonPiso(boolean iluminado, boolean funcionando, int piso) {
        super(iluminado, funcionando);
        this.piso = piso;
    }

    public int getPiso() {
        return piso;
    }

    public void Presionar() {
        if(!funcionando) {
            System.out.println("El botón del piso " + piso + " está fallando y no puede ser presionado.");
            return;
        }
        iluminarBoton();
        emitirSonido();
        System.out.println("El botón del piso " + piso + " ha sido presionado.");
    }

    public String toString() {
        return "BotonPiso{" +
                "piso=" + piso +
                ", iluminar=" + iluminar +
                ", funcionando=" + funcionando +
                '}';
    }

}