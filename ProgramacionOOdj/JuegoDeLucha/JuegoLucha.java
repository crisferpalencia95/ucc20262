package ProgramacionOOdj.JuegoDeLucha;
import java.util.Random;
import java.util.ArrayList;

public class JuegoLucha {
    private Personaje jugador1;
    private Personaje jugador2;
    
    public JuegoLucha(Personaje jugador1, Personaje jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
    }

    public void iniciarPelea() {
        System.out.println("La pelea entre " + jugador1.getNombre() + " y " + jugador2.getNombre() + " ha comenzado.");

        while (jugador1.estaVivo() && jugador2.estaVivo()) {
            turno(jugador1, jugador2);
            if(jugador2.estaVivo()) {
                turno(jugador2, jugador1);
            }
        }

        if (jugador1.estaVivo()) {
            System.out.println(jugador1.getNombre() + " ha ganado la pelea.");
        } else {
            System.out.println(jugador2.getNombre() + " ha ganado la pelea.");
        }
    }

    private void turno(Personaje atacante, Personaje defensor) {
        System.out.println(atacante.getNombre() + " ataca a " + defensor.getNombre() + ".");
        Random random = new Random();
        int indicePoder = random.nextInt(atacante.getSeleccionados().size());
        atacante.atacar(defensor, atacante.getSeleccionados().get(indicePoder));
        System.out.println("Vida de " + defensor.getNombre() + ": " + defensor.getVida());
    }
}