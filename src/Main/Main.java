package Main;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * Main class for the 2D Camera Platformer.
 * Handles the game loop, state management, and primary window setup.
 */
public class Main extends JPanel implements Runnable, MouseListener, MouseMotionListener, KeyListener {

    public static final int SCREEN_WIDTH = 800;
    public static final int SCREEN_HEIGHT = 800;

    private boolean running = true;
    private double deltaTime;

    TileManager tileM = new TileManager(this);
    public Player player;
    public GameStateManager stateManager;
    public MenuManager menuManager;
    public CalculationManager calculationManager;
    public CollisionChecker cChecker = new CollisionChecker(this, tileM);

    public String userAnswerInput = "";
    public String calculationMessage = "";

    public Main() {
        stateManager = new GameStateManager(GameState.MENU);
        this.player = new Player(this);
        this.setFocusable(true);
        this.addKeyListener(this); // Register Main as KeyListener

        menuManager = new MenuManager(this, stateManager);
        calculationManager = new CalculationManager(this);

        this.addMouseListener(this);
        this.addMouseMotionListener(this);

        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
    }

    @Override
    public void run() {
        long initialTime = System.nanoTime();

        while (running) {
            long currentTime = System.nanoTime();
            deltaTime = (currentTime - initialTime) / 1_000_000_000.0;
            initialTime = currentTime;

            if (stateManager.get() == GameState.GAME) {
                player.update(deltaTime);
            } else if (stateManager.get() == GameState.MENU || stateManager.get() == GameState.PAUSE || stateManager.get() == GameState.CALCULATION) {
                menuManager.update();
            }

            repaint();

            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        if (stateManager.get() == GameState.GAME) {
            this.setBackground(Color.BLACK);
            int cameraX = player.getWorldX() - player.getScreenX();
            int cameraY = player.getWorldY() - player.getScreenY();

            tileM.draw(g2d);
            player.draw(g2d, cameraX, cameraY);

        } else {
            this.setBackground(Color.DARK_GRAY);
            menuManager.draw(g);
        }
    }

    // Mouse events → only needed for UI interaction
    @Override public void mouseMoved(MouseEvent e) { menuManager.mouseMoved(e); }
    @Override public void mouseDragged(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) { menuManager.mouseClicked(e); }
    @Override public void mousePressed(MouseEvent e) { menuManager.mousePressed(e); }
    @Override public void mouseReleased(MouseEvent e) { menuManager.mouseReleased(e); }
    @Override public void mouseEntered(MouseEvent e) { menuManager.mouseEntered(e); }
    @Override public void mouseExited(MouseEvent e) { menuManager.mouseExited(e); }

    // ✅ Handle typing input for calculation
    @Override
    public void keyPressed(KeyEvent e) {
        if (stateManager.get() == GameState.CALCULATION) {
            calculationManager.handleKeyPress(e.getKeyCode());
            repaint(); // Show updated input/message
            return;    // Do not pass key to player
        }

        // Forward to player only if in GAME state
        if (stateManager.get() == GameState.GAME) {
            player.keyPressed(e);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (stateManager.get() == GameState.GAME) {
            player.keyReleased(e);
        }
    }

    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Camera Platformer");
        Main panel = new Main();

        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        new Thread(panel).start();
    }
}