import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.*;

/**
 * Canvas is a class to allow for simple graphical drawing on a canvas.
 * This is a modification of the general purpose Canvas, specially made for
 * the BlueJ "shapes" example. 
 *
 * @author: Bruce Quig
 * @author: Michael Kölling (mik)
 *
 * @version 2016.02.29
 */
public class Canvas
{
    private static Canvas canvasSingleton;

    public static Canvas getCanvas()
    {
        if(canvasSingleton == null) {
            canvasSingleton = new Canvas("Juego de cartas", 800, 600, Color.decode("#800000")); // Fondo verde
        }
        canvasSingleton.setVisible(true);
        return canvasSingleton;
    }

    private JFrame frame;
    private CanvasPane canvas;
    private Graphics2D graphic;
    private Color backgroundColor;
    private Image canvasImage;
    private List<Object> objects;
    private HashMap<Object, ShapeDescription> shapes;
    // --- NUEVO: Para manejar texto ---
    private HashMap<Object, List<TextDescription>> texts;

    private Canvas(String title, int width, int height, Color bgColor)
    {
        frame = new JFrame();
        canvas = new CanvasPane();
        frame.setContentPane(canvas);
        frame.setTitle(title);
        frame.setLocation(30, 30);
        canvas.setPreferredSize(new Dimension(width, height));
        backgroundColor = bgColor;
        frame.pack();
        objects = new ArrayList<Object>();
        shapes = new HashMap<Object, ShapeDescription>();
        // --- NUEVO: Inicializar el HashMap de textos ---
        texts = new HashMap<>();
    }

    public void setVisible(boolean visible)
    {
        if(graphic == null) {
            Dimension size = canvas.getSize();
            canvasImage = canvas.createImage(size.width, size.height);
            graphic = (Graphics2D)canvasImage.getGraphics();
            graphic.setColor(backgroundColor);
            graphic.fillRect(0, 0, size.width, size.height);
            graphic.setColor(Color.black);
        }
        frame.setVisible(visible);
    }

    public void draw(Object referenceObject, String color, Shape shape)
    {
        objects.remove(referenceObject);
        objects.add(referenceObject);
        shapes.put(referenceObject, new ShapeDescription(shape, color));
        redraw();
    }
 
    public void erase(Object referenceObject)
    {
        objects.remove(referenceObject);
        shapes.remove(referenceObject);
        // --- NUEVO: También borrar el texto asociado ---
        texts.remove(referenceObject);
        redraw();
    }

    // --- NUEVO MÉTODO: Para dibujar texto ---
    public void drawString(Object referenceObject, String text, int x, int y, String color, Font font) {
        // Si el objeto no está en la lista principal de objetos, lo añadimos
        if (!objects.contains(referenceObject)) {
            objects.add(referenceObject);
        }
        // Obtenemos la lista de textos para este objeto, o creamos una nueva si no existe
        List<TextDescription> textList = texts.computeIfAbsent(referenceObject, k -> new ArrayList<>());
        textList.add(new TextDescription(text, x, y, color, font));
        redraw();
    }
    
    // --- NUEVO MÉTODO: Para borrar solo el texto de un objeto ---
     public void eraseText(Object referenceObject) {
        texts.remove(referenceObject);
        redraw();
    }


    public void setForegroundColor(String colorString)
    {
        if(colorString.equals("red")) {
            graphic.setColor(new Color(235, 25, 25));
        }
        else if(colorString.equals("black")) {
            graphic.setColor(Color.black);
        }
        else if(colorString.equals("blue")) {
            graphic.setColor(new Color(30, 75, 220));
        }
        else if(colorString.equals("yellow")) {
            graphic.setColor(new Color(255, 230, 0));
        }
        else if(colorString.equals("green")) {
            graphic.setColor(new Color(80, 160, 60));
        }
        else if(colorString.equals("magenta")) {
            graphic.setColor(Color.magenta);
        }
        else if(colorString.equals("white")) {
            graphic.setColor(Color.white);
        }
        else {
            graphic.setColor(Color.black);
        }
    }

    public void wait(int milliseconds)
    {
        try
        {
            Thread.sleep(milliseconds);
        } 
        catch (Exception e)
        {
            // ignoring exception at the moment
        }
    }

    private void redraw()
    {
        erase();
        for(Object shape : objects) {
            // Dibuja las formas
            if (shapes.containsKey(shape)) {
                shapes.get(shape).draw(graphic);
            }
            // --- NUEVO: Dibuja los textos asociados ---
            if (texts.containsKey(shape)) {
                for (TextDescription td : texts.get(shape)) {
                    td.draw(graphic);
                }
            }
        }
        canvas.repaint();
    }
       
    private void erase()
    {
        Color original = graphic.getColor();
        graphic.setColor(backgroundColor);
        Dimension size = canvas.getSize();
        graphic.fill(new Rectangle(0, 0, size.width, size.height));
        graphic.setColor(original);
    }

    private class CanvasPane extends JPanel
    {
        public void paint(Graphics g)
        {
            g.drawImage(canvasImage, 0, 0, null);
        }
    }
    
    private class ShapeDescription
    {
        private Shape shape;
        private String colorString;

        public ShapeDescription(Shape shape, String color)
        {
            this.shape = shape;
            colorString = color;
        }

        public void draw(Graphics2D graphic)
        {
            setForegroundColor(colorString);
            graphic.fill(shape);
        }
    }
    
    // --- NUEVA CLASE INTERNA: Para describir un objeto de texto ---
    private class TextDescription {
        private String text;
        private int x;
        private int y;
        private String colorString;
        private Font font;

        public TextDescription(String text, int x, int y, String color, Font font) {
            this.text = text;
            this.x = x;
            this.y = y;
            this.colorString = color;
            this.font = font;
        }

        public void draw(Graphics2D graphic) {
            setForegroundColor(colorString);
            graphic.setFont(font);
            graphic.drawString(text, x, y);
        }
    }
}