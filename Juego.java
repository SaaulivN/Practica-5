import java.util.ArrayList;

public class Juego {
    public static void main(String[] args) {
        // Crear y barajar el mazo
        Mazo mazo = new Mazo();
        mazo.barajarMazo();

        // Crear jugadores
        ArrayList<Jugador> jugadores = new ArrayList<>();
        jugadores.add(new Jugador("Ana"));
        jugadores.add(new Jugador("Luis"));
        jugadores.add(new Jugador("Pedro"));
        jugadores.add(new Jugador("Maria"));

        // Repartir cartas a los jugadores y guardar las manos
        ArrayList<ArrayList<Carta>> manos = new ArrayList<>();
        for (int j = 0; j < jugadores.size(); j++) {
            ArrayList<Carta> mano = new ArrayList<>();
            for (int k = 0; k < 7; k++) {
                if (!mazo.getMazo().isEmpty()) {
                    Carta carta = mazo.getMazo().remove(0);
                    mano.add(carta);
                    jugadores.get(j).agregarCartaAMano(carta);
                }
            }
            manos.add(mano);
        }

        // Mostrar cartas repartidas
        for (int i = 0; i < jugadores.size(); i++) {
            System.out.println("Cartas de " + jugadores.get(i).getNombre() + ":");
            for (Carta carta : manos.get(i)) {
                System.out.println("  " + carta);
            }
            System.out.println();
        }

        // Las cartas que quedan en el mazo se agregan a la pila de cartas no repartidas
        while (!mazo.getMazo().isEmpty()) {
            mazo.agregarCartaAPila(mazo.getMazo().remove(0));
        }

        // Mostrar estado de la pila de cartas no repartidas
        System.out.println("Pozo de cartas:");
        for (Carta carta : mazo.getPilaCartas()) {
            System.out.println("  " + carta);
        }

        // Regresar una carta de la pila al mazo
        Carta cartaDevuelta = mazo.quitarCartaDePila();
        if (cartaDevuelta != null) {
            mazo.getMazo().add(cartaDevuelta);
            System.out.println("\nSe regresó la carta al mazo: " + cartaDevuelta);
        }

        // Mostrar estado final del mazo
        System.out.println("\n Mazo:");
        for (Carta carta : mazo.getMazo()) {
            System.out.println("  " + carta);
        }
        System.out.println("\nFin del juego.\n");
    }
}
