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
        System.out.println("El botón del piso " + piso + " ha sido presionado.");
        if(!iluminar) {
            iluminarBoton();
        }
    }

    public void iluminarBoton() {
      iluminar = true;
      System.out.println("El botón del piso " + piso + " está iluminado.");
    }

    public String toString() {
        return "BotonPiso{" +
                "piso=" + piso +
                ", iluminar=" + iluminar +
                ", funcionando=" + funcionando +
                '}';
    }

}