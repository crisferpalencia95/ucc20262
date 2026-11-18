package ProgramacionOOdj.ProyectoPOO;

public class BotonAscensor extends Boton {

    public BotonAscensor(boolean iluminado, boolean funcionando) {
        super(iluminado, funcionando);
    }

    public void presionar(){
        if(!funcionando) {
            System.out.println("El botón del ascensor está fallando y no puede ser presionado.");
            return;
        }
        iluminarBoton();
        emitirSonido();
        System.out.println("El botón del ascensor ha sido presionado.");
    }

    public String toString() {
        return "BotonAscensor{" +
                "iluminar=" + iluminar +
                ", funcionando=" + funcionando +
                '}';
    }
}