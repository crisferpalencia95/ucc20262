package ProgramacionOOdj.ProyectoPOO;

public class PuertaPiso extends Puerta {
    
    private int numeroPiso;

    public PuertaPiso(int numeroPiso) {
        super();
        this.numeroPiso = numeroPiso;
    }

    public int getNumeroPiso() {
        return numeroPiso;
    }

    public void setNumeroPiso(int numeroPiso) {
        this.numeroPiso = numeroPiso;
    }

    @Override
    public String toString() {
        return "PuertaPiso{" +
                "numeroPiso=" + numeroPiso +
                '}';
    }
}
