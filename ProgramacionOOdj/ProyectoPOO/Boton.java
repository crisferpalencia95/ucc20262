package ProgramacionOOdj.ProyectoPOO;

public abstract class Boton {
    protected boolean iluminar;
    protected boolean funcionando;

    public Boton(boolean iluminado, boolean funcionando) {
        this.iluminar = iluminado;
        this.funcionando = funcionando;
    }

    public void setFuncionando(boolean funcionando) {
        this.funcionando = funcionando;
    }

    public void setIluminado(boolean iluminado) {
        this.iluminar = iluminado;
    }

    public void presionar() {}

    public void iluminarBoton() {}

    public void apagarIluminacion() {
        iluminar = false;
        System.out.println("El botón se apaga.");
    }

    public String emitirSonido() {
        return "Beep!";
    }

   
}
