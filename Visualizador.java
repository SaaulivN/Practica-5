
public class Visualizador {

    public static void main(String[] args) {
        mostrarCartaRandom();
    }

    public static void mostrarCartaRandom() {
        Mazo mazo = new Mazo();
        mazo.barajarMazo();
        if (!mazo.getMazo().isEmpty()) {
            Carta carta = mazo.getMazo().get(0);
            CartaGrafica cg = new CartaGrafica(carta, 300, 200);
            cg.makeVisible();
        }
    }
}