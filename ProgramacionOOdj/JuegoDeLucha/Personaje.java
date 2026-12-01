package ProgramacionOOdj.JuegoDeLucha;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Personaje {
    private String nombre;
    private int puntosDeVida;
    private final int MAX_DANO = 30;
    private final int MIN_DANO = 10;
    private ListaDePoderes listaDePoderes = new ListaDePoderes();
    private ArrayList<ListaDePoderes> seleccionados;


    public Personaje(String nombre, int puntosDeVida, ArrayList<ListaDePoderes> seleccionados) {
        this.nombre = nombre;
        this.puntosDeVida = 100;
        ArrayList<Poderes> poderes = listaDePoderes.getPoderes();
        Collections.shuffle(poderes);

        for (int i = 0; i < 4; i++) {
            this.seleccionados.add(poderes.get(i));
        }          
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return puntosDeVida;
    }

    public ArrayList<ListaDePoderes> getSeleccionados() {
        return seleccionados;
    }
    
    public void atacar(Personaje oponente, ListaDePoderes poder) {
        Random random = new Random();
        int dano = random.nextInt(MAX_DANO - MIN_DANO + 1) + MIN_DANO;
        oponente.recibirDano(dano);
        System.out.println(nombre + " ataca a " + oponente.getNombre() + " con " + poder.getNombre() + " causando " + dano + " de daño.");
    }

    public void recibirDano(int dano) {
        puntosDeVida -= dano;
        if (puntosDeVida < 0) {
            puntosDeVida = 0;
        }
    }

    public boolean estaVivo() {
        return puntosDeVida > 0;
    }

    
}