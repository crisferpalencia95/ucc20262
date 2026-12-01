package ProgramacionOOdj.JuegoDeLucha;
import java.util.ArrayList;

public class ListaDePoderes {

    private ArrayList<Poderes> poderes = new ArrayList<>();

    public ListaDePoderes() {
        poderes.add(new Poderes("Gancho Izquierdo", 1));
        poderes.add(new Poderes("Gancho Derecho", 2));
        poderes.add(new Poderes("Combo de Puños", 3));
        poderes.add(new Poderes("Patada Giratoria", 4));
        poderes.add(new Poderes("Golpe de Codo", 5));
        poderes.add(new Poderes("Rodillazo", 6));
        poderes.add(new Poderes("Cabezazo", 7));
        poderes.add(new Poderes("Lanzamiento", 8));
        poderes.add(new Poderes("Super Golpe", 9));
        poderes.add(new Poderes("Doble Patada", 10));
    }

    public ArrayList<Poderes> getPoderes() {
        return poderes;
    }
}