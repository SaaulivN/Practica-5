import java.util.ArrayList;

public class Jugador {
    private String nombre;
    private int puntaje;
    private ArrayList<Carta> mano;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntaje = 0;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getPuntaje() {
        return puntaje;
    }
    
    public void agregarPuntaje(int puntos) {
        this.puntaje += puntos;
    }

    public String toString(){
        return "Jugador: " + nombre + ", Puntaje: " + puntaje;
    }  

    public void agregarCartaAMano(Carta carta) {
        if (mano == null) {
            mano = new ArrayList<>();
        }
        mano.add(carta);
    }

    public ArrayList<Carta> getMano() {
        return mano;
    }
}   