import java.util.ArrayList;
import java.util.Collections;

public class Mazo {
    private ArrayList<Carta> mazo;
    private ArrayList<Carta> pilaCartas = new ArrayList<>();

    public Mazo() {
        mazo = new ArrayList<>();

        for (int i = 1; i <= 13; i++) {
            mazo.add(new Carta(Carta.Figura.CORAZONES, i));
            mazo.add(new Carta(Carta.Figura.DIAMANTES, i));
            mazo.add(new Carta(Carta.Figura.TREBOLES, i));
            mazo.add(new Carta(Carta.Figura.ESPADAS, i));
        }
    }

    public void barajarMazo() {
        Collections.shuffle(mazo);
    }

    public void ordenar() {
        Collections.sort(mazo, (c1, c2) -> {
            if (c1.getfigura().equals(c2.getfigura())) {
                return Integer.compare(c1.getValor(), c2.getValor());
            } else {
                return c1.getfigura().compareTo(c2.getfigura());
            }
        });
    }

    public void repartirCartas(int numJugadores) {
        ArrayList<ArrayList<Carta>> manos = new ArrayList<>();
        for (int j = 0; j < numJugadores; j++) {
            ArrayList<Carta> mano = new ArrayList<>();
            for (int k = 0; k < 7; k++) {
                if (!mazo.isEmpty()) {
                    mano.add(mazo.remove(0));
                }
            }
            manos.add(mano);
        }
    }

    public ArrayList<Carta> getMazo() {
        return mazo;
    }

    public void agregarCartaAPila(Carta carta) {
        pilaCartas.add(carta);
    }

    public Carta quitarCartaDePila() {
        if (!pilaCartas.isEmpty()) {
            return pilaCartas.remove(pilaCartas.size() - 1);
        }
        return null;
    }

    public ArrayList<Carta> getPilaCartas() {
        return pilaCartas;
    }
    
}
