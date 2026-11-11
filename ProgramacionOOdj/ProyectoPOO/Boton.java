package ProgramacionOOdj.ProyectoPOO;

public class Boton {
    protected boolean iluminar;
    protected boolean funcionando;
    protected boolean sonar;

    public Boton() {
        this.iluminar = false;
        this.funcionando = true;
        this.sonar = false;
    }

    public void presionar() {}

    public void iluminarBoton() {
        if (funcionando) {
            iluminar = true;
            System.out.println("El botón se ilumina.");
        }
    }

    public void apagarIluminacion() {
        iluminar = false;
        System.out.println("El botón se apaga.");
    }

    public  void emitirSonido() {
        if (funcionando) {
            sonar = true;
            System.out.println("El botón emite un sonido.");
        }
    }

    public boolean estaFallando() {
        return !funcionando;
    }

    public boolean estaIluminado() {
        return iluminar;
    }

    public void setFuncionando(boolean funcionando) {
        this.funcionando = funcionando;
    }
}
