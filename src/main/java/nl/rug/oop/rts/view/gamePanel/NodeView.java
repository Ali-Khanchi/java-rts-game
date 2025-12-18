package nl.rug.oop.rts.view.gamePanel;

import nl.rug.oop.rts.model.graphStuff.Node;
import nl.rug.oop.rts.util.TextureLoader;
import java.awt.*;
import java.util.ArrayList;

/**
 * NodeView class.
 */
public class NodeView {
    private final String textureName;
    private final int height;
    private final int width;
    private final int x;
    private final int y;
    private final ArrayList<String> armyViews = new ArrayList<>();

    /**
     * Constructor for NodeView.
     * @param textureName name of the texture.
     * @param height height of the texture.
     * @param width width of the texture.
     * @param x x coordinate of the texture.
     * @param y y coordinate of the texture.
     */

    public NodeView(String textureName, int height, int width, int x, int y) {
        this.textureName = textureName;
        this.height = height;
        this.width = width;
        this.x = x;
        this.y = y;
    }

    public NodeView(String textureName, int x, int y) {
        this(textureName, 50, 50, x, y);
    }

    public NodeView(int x, int y) {
        this("node1", x, y);
    }

    /**
     * Constructor for NodeView.
     * @param textureName name of the texture.
     * @param node node to be drawn.
     */

    public NodeView(String textureName, Node node) {
        this(textureName, node.getHeight(), node.getWidth(), node.getX(), node.getY());
        for(int i = 0; i < node.getArmies().size(); i++) {
            armyViews.add(node.getArmies().get(i).getTexture());
        }
    }

    /**
     * Draws the node.
     * @param g2d graphics.
     */
    public void drawNode(Graphics2D g2d) {
        g2d.drawImage(TextureLoader.getInstance().getTexture(textureName, width, height),
            x, y, null);
        for (int i = 0; i < armyViews.size(); i++) {
            g2d.drawImage(TextureLoader.getInstance().getTexture(armyViews.get(i),
                width / 2, height / 2), x + i * 20, y, null);
        }
        g2d.setColor(Color.GREEN);
    }
}
