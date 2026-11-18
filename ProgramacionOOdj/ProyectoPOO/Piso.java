package ProgramacionOOdj.ProyectoPOO;

public class Piso {
    private int numero;
    private BotonPiso botonSubir;
    private BotonPiso botonBajar;

    public Piso(int numero, int pisoMaximo) {
        this.numero = numero;
        if (numero < pisoMaximo) {
            botonSubir = new BotonPiso(false, true, numero);
        }
        if (numero > 1) {
            botonBajar = new BotonPiso(false, true, numero);
        }
    }

    public void solicitarAscensor(int direccion) {
        if (direccion > 0) {
            botonSubir.Presionar();
        } else {
            botonBajar.Presionar();
        }
    }

}
