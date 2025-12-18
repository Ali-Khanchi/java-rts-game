package nl.rug.oop.rts.view.gamePanel;

import nl.rug.oop.rts.model.graphStuff.Node;

import nl.rug.oop.rts.util.TextureLoader;
import java.awt.*;

/**
 * Class used to draw edges on component.
 */
public class EdgeView {
    private final int x1;
    private final int y1;
    private final int x2;
    private final int y2;
    private String selectedTextureName;
    private Boolean hasArmy;

    /**
     * Initialises edge with coordinates used for drawing.
     * @param x1 x-position of first pivot
     * @param y1 y-position of first pivot
     * @param x2 x-position of second pivot
     * @param y2 y-position of second pivot
     */
    public EdgeView(int x1, int y1, int x2, int y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.hasArmy = false;
    }

    public EdgeView(Node node1, Node node2) {
        this(node1.xCentre(), node1.yCentre(), node2.xCentre(), node2.yCentre());
    }

    /**
     * Initialises edge with coordinates used for drawing.
     * @param node1 first pivot
     * @param node2 second pivot
     * @param selectedTextureName texture used for drawing
     */

    public EdgeView(Node node1, Node node2, String selectedTextureName) {
        this(node1.xCentre(), node1.yCentre(), node2.xCentre(), node2.yCentre());
        this.selectedTextureName = selectedTextureName;
        this.hasArmy = true;
    }

    /**
     * Draws edge on component.
     * @param g2d graphics object used for drawing
     */

    public void drawEdge(Graphics2D g2d) {
        g2d.setColor(Color.BLACK);
        Stroke dashed = new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
            0, new float[]{9}, 0);
        g2d.setStroke(dashed);

        g2d.drawLine(x1, y1, x2, y2);
        int centx = (x1 + x2) / 2;
        int centy = (y1 + y2) / 2;
        Image image = TextureLoader.getInstance().getTexture(selectedTextureName, 30, 30);
        if(hasArmy) {
            g2d.drawImage(image, centx - 15, centy - 15, null);
        }
    }

    /**
     * draws an edge with a special texture to indicate it was selected.
     * @param g2d graphics to draw edge
     */
    public void drawSelected(Graphics2D g2d) {
        g2d.setColor(Color.RED);
        Stroke dashed = new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
            0, new float[]{9}, 0);
        g2d.setStroke(dashed);

        g2d.drawLine(x1, y1, x2, y2);
        int centx = (x1 + x2) / 2;
        int centy = (y1 + y2) / 2;
        Image image = TextureLoader.getInstance().getTexture(selectedTextureName, 30, 30);
        if(hasArmy) {
            g2d.drawImage(image, centx - 15, centy - 15, null);
        }
    }
}
