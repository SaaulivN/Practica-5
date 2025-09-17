public class Carta {
    private Figura figura;
    private int valor;

    public enum Figura{
         CORAZONES, DIAMANTES, TREBOLES, ESPADAS
    }

    public Carta(Figura figura, int valor) {
        this.figura = figura;
        this.valor = valor;
    }

    public Carta() {
        this.figura = Figura.CORAZONES;
        this.valor = 7;
    }

    public Figura getfigura() {
        return figura;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        if (valor == 11) {
            return "J de " + figura;
        } else if (valor == 12) {
            return "Q de " + figura;
        } else if (valor == 13) {
            return "K de " + figura;
        } else if (valor == 1) {
            return "A de " + figura;
        } else {
            return valor + " de " + figura;
        }
    }
    
}
