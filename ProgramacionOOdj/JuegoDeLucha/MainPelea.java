package ProgramacionOOdj.JuegoDeLucha;
import java.util.ArrayList;

public class MainPelea {
    public static void main(String[] args) {
        Personaje jugador1 = new Personaje("Jugador1", 100, new ArrayList<>());
        Personaje jugador2 = new Personaje("Jugador2", 100, new ArrayList<>());
        JuegoLucha juego = new JuegoLucha(jugador1, jugador2);
        juego.iniciarPelea();
    }
}