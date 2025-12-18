package nl.rug.oop.rts.view.mainFrame;

import nl.rug.oop.rts.util.SoundPlayer;
import nl.rug.oop.rts.controller.BattleOccuredListener;
import nl.rug.oop.rts.controller.EdgeInteractedListener;
import nl.rug.oop.rts.controller.NodeInteractedListener;
import nl.rug.oop.rts.model.graphStuff.Edge;
import nl.rug.oop.rts.model.graphStuff.Graph;
import nl.rug.oop.rts.model.graphStuff.Node;
import nl.rug.oop.rts.view.gamePanel.GamePanel;
import nl.rug.oop.rts.view.mainFrame.optionsMenu.EdgeMenu;
import nl.rug.oop.rts.view.mainFrame.optionsMenu.NodeMenu;

import javax.swing.*;
import java.awt.*;

/**
 * The main frame of the program.
 */
public class MainFrame extends JFrame implements NodeInteractedListener, EdgeInteractedListener, BattleOccuredListener {
    private final JSplitPane jsp;
    private final JPanel nodeMenu;
    private final JPanel edgeMenu;
    private final JPanel selectItemPanel;
    private int sizeOpt;

    /**
     * Constructor for the main frame.
     */
    public MainFrame() {
        super("The One Game To Rule Them All");
        super.setResizable(false);
        Graph graph = new Graph();
        graph.addNodeSelectedListener(this);
        graph.addEdgeSelectedListener(this);
        graph.addBattleOccuredListener(this);
        sizeOpt = 200;

        BorderLayout OverAllLayout = new BorderLayout();
        GamePanel gamePanel = new GamePanel(graph);
        graph.addGraphListener(gamePanel);

        nodeMenu = new NodeMenu(graph);
        graph.addNodeSelectedListener((NodeInteractedListener) nodeMenu);

        edgeMenu = new EdgeMenu(graph);
        graph.addEdgeSelectedListener((EdgeInteractedListener) edgeMenu);

        selectItemPanel = new SelectItemPanel();

        Container topMenu = new TopMenu(graph);
        graph.addNodeSelectedListener((NodeInteractedListener) topMenu);
        graph.addEdgeSelectedListener((EdgeInteractedListener) topMenu);

        jsp = new JSplitPane();
        jsp .setRightComponent(gamePanel);
        jsp .setLeftComponent(selectItemPanel);
        jsp .setDividerLocation(sizeOpt);

        setLayout(OverAllLayout);
        add(jsp , BorderLayout.CENTER);
        add(topMenu, BorderLayout.NORTH);
        setSize(800, 800);
        setVisible(true);
    }

    @Override
    public void nodeSelected(Node node) {
        SoundPlayer.getInstance().playSound("DepTimeTick");
        sizeOpt = jsp.getDividerLocation();
        jsp.setLeftComponent(nodeMenu);
        jsp.setDividerLocation(sizeOpt);
    }

    @Override
    public void nodeDeselected() {
        sizeOpt = jsp.getDividerLocation();
        jsp.setLeftComponent(selectItemPanel);
        jsp.setDividerLocation(sizeOpt);
    }

    @Override
    public void edgeSelected(Edge edge) {
        SoundPlayer.getInstance().playSound("ButtonClick");
        sizeOpt = jsp.getDividerLocation();
        jsp.setLeftComponent(edgeMenu);
        jsp.setDividerLocation(sizeOpt);
    }

    @Override
    public void edgeDeselected() {
        sizeOpt = jsp.getDividerLocation();
        jsp.setLeftComponent(selectItemPanel);
        jsp.setDividerLocation(sizeOpt);
    }

    @Override
    public void onBattleOccured(boolean armyDefeated) {
        if(armyDefeated) {
            JOptionPane.showMessageDialog(this, "Battle Occured, an army died");
        }
    }
}
