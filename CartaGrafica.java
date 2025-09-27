import java.awt.Font;
import java.awt.Rectangle;

public class CartaGrafica {
    private Carta carta;
    private boolean isVisible;
    private int xPosition;
    private int yPosition;

    private static final int ANCHO_CARTA = 80;
    private static final int ALTO_CARTA = 120;

    public CartaGrafica(Carta carta, int x, int y) {
        this.carta = carta;
        this.isVisible = false;
        this.xPosition = x;
        this.yPosition = y;
    }

    public void makeVisible() {
        isVisible = true;
        draw();
    }

    public void makeInvisible() {
        erase();
        isVisible = false;
    }

    private void draw() {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            
            // Dibuja el cuerpo blanco de la carta
            canvas.draw(this, "white", new Rectangle(xPosition, yPosition, ANCHO_CARTA, ALTO_CARTA));

            // Determina el color y el emoji según la figura
            String color = "black";
            String emoji = "";
            switch (carta.getfigura()) {
                case CORAZONES:
                    color = "red";
                    emoji = "♥";
                    break;
                case DIAMANTES:
                    color = "red";
                    emoji = "♦";
                    break;
                case TREBOLES:
                    color = "black";
                    emoji = "♣";
                    break;
                case ESPADAS:
                    color = "black";
                    emoji = "♠";
                    break;
            }

            // Obtiene el valor de la carta (A, K, Q, J, 10, etc.)
            String valor = carta.toString().split(" ")[0];

            // Define las fuentes a utilizar
            Font fuentePequeña = new Font("Arial", Font.BOLD, 16);
            Font fuenteGrande = new Font("Arial", Font.PLAIN, 40);
            
            // Dibuja el valor y el emoji en la esquina superior izquierda
            canvas.drawString(this, valor + emoji, xPosition + 5, yPosition + 20, color, fuentePequeña);
            
            // Dibuja el emoji grande en el centro
            canvas.drawString(this, emoji, xPosition + 25, yPosition + 75, color, fuenteGrande);
        }
    }

    private void erase() {
        if (isVisible) {
            Canvas canvas = Canvas.getCanvas();
            canvas.erase(this);
        }
    }
}