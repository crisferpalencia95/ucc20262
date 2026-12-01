package ProgramacionOOdj.JuegoDeLucha;
import java.util.ArrayList;

public class ListaDePoderes {

    private ArrayList<Poder> poderes = new ArrayList<>();

    public ListaDePoderes() {
        poderes.add(new Poder("Gancho Izquierdo", 1));
        poderes.add(new Poder("Gancho Derecho", 2));
        poderes.add(new Poder("Combo de Puños", 3));
        poderes.add(new Poder("Patada Giratoria", 4));
        poderes.add(new Poder("Golpe de Codo", 5));
        poderes.add(new Poder("Rodillazo", 6));
        poderes.add(new Poder("Cabezazo", 7));
        poderes.add(new Poder("Lanzamiento", 8));
        poderes.add(new Poder("Super Golpe", 9));
        poderes.add(new Poder("Doble Patada", 10));
    }

    public ArrayList<Poder> getPoderes() {
        return poderes;
    }
}