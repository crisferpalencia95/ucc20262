package ProgramacionOOdj.JuegoDeLucha;
import java.util.ArrayList;

public class MainPelea {
    public static void main(String[] args) {
        Personaje jugador1 = new Personaje("CrisKiller");
        Personaje jugador2 = new Personaje("ElGancho");
        JuegoLucha juego = new JuegoLucha(jugador1, jugador2);
        juego.iniciarPelea();
    }
}