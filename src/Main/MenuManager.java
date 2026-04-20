package Main;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.Random;

public class MenuManager implements MouseListener, MouseMotionListener {

    private Button playButton;
    private Button quitButton;
    private Button pauseButton;
    private Button calculateButton;
    private Main gamePanel;
    private GameStateManager gameState;
    private Random rand;


    public MenuManager(Main gamePanel, GameStateManager gameState) {
        this.gamePanel = gamePanel;
        this.gameState = gameState;

        rand = new Random();

        int centerX = Main.SCREEN_WIDTH / 2 - 50;
        playButton = new Button(centerX, Main.SCREEN_HEIGHT / 2, "PLAY", 100, 50);
        pauseButton = new Button(centerX, Main.SCREEN_HEIGHT / 2, "RESUME", 100, 50);
        quitButton = new Button(centerX, Main.SCREEN_HEIGHT / 2 + 100, "QUIT", 100, 50);
        calculateButton = new Button(centerX - 50,  200, "GET MORE BOOMERANGS", 200, 100);
    }
    public void update() {
        if (gameState.get() == GameState.MENU) {
            if (playButton.isClicked()) {
                gameState.set(GameState.GAME);
                playButton.resetClicked();
            }
            if (quitButton.isClicked()) {
                System.exit(0);
            }
        }
        else if (gameState.get() == GameState.PAUSE) {
            if (pauseButton.isClicked()) {
                gameState.set(GameState.GAME);
                pauseButton.resetClicked();
            }
            if (quitButton.isClicked()) {
                System.exit(0);
            }
            if (calculateButton.isClicked()) {
                gamePanel.calculationManager.generateQuestion(); // ✅ Ensure numbers are set
                gameState.set(GameState.CALCULATION);
                calculateButton.resetClicked();
            }
        }
    }

    public void draw(Graphics g) {
        if (gameState.get() == GameState.MENU) {
            playButton.draw(g);
            quitButton.draw(g);
        } else if (gameState.get() == GameState.PAUSE) {
            pauseButton.draw(g);
            quitButton.draw(g);
            calculateButton.draw(g);
        }
        else if (gameState.get() == GameState.CALCULATION) {
            drawCalculationScreen((Graphics2D) g);
        }
    }

    private void drawCalculationScreen(Graphics2D g2) {
        g2.setColor(new Color(30, 30, 30));
        g2.fillRect(0, 0, Main.SCREEN_WIDTH, Main.SCREEN_HEIGHT);

        // Panel Box
        int boxWidth = 400;
        int boxHeight = 350;
        int boxX = (Main.SCREEN_WIDTH - boxWidth) / 2;
        int boxY = (Main.SCREEN_HEIGHT - boxHeight) / 2;

        g2.setColor(new Color(60, 60, 60));
        g2.fillRoundRect(boxX, boxY, boxWidth, boxHeight, 30, 30);

        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(boxX, boxY, boxWidth, boxHeight, 30, 30);

        // Title
        g2.setFont(new Font("Courier New", Font.BOLD, 26));
        String title = "BOOMERANG CHALLENGE!";
        int titleX = boxX + (boxWidth - g2.getFontMetrics().stringWidth(title)) / 2;
        g2.drawString(title, titleX, boxY + 50);

        // Draw the multiplication question
        g2.setFont(new Font("Courier New", Font.BOLD, 32));
        String question = gamePanel.calculationManager.num1 + " × " + gamePanel.calculationManager.num2 + " =";
        int qX = boxX + 40;
        int qY = boxY + 150;
        g2.drawString(question, qX, qY);

        // Input Box
        int inputBoxX = qX + g2.getFontMetrics().stringWidth(question) + 20;
        int inputBoxY = qY - 32;
        int inputBoxWidth = 100;
        int inputBoxHeight = 40;

        g2.setColor(Color.BLACK);
        g2.fillRect(inputBoxX, inputBoxY, inputBoxWidth, inputBoxHeight);
        g2.setColor(Color.WHITE);
        g2.drawRect(inputBoxX, inputBoxY, inputBoxWidth, inputBoxHeight);

        // Display user's current input
        g2.setFont(new Font("Courier New", Font.BOLD, 24));
        String typed = gamePanel.userAnswerInput;
        int typedX = inputBoxX + (inputBoxWidth - g2.getFontMetrics().stringWidth(typed)) / 2;
        int typedY = inputBoxY + inputBoxHeight - 10;
        g2.drawString(typed, typedX, typedY);

        // Instruction
        g2.setFont(new Font("Courier New", Font.PLAIN, 16));
        String msg = "Press ENTER to check your answer";
        int msgX = boxX + (boxWidth - g2.getFontMetrics().stringWidth(msg)) / 2;
        g2.drawString(msg, msgX, boxY + 220);

        // Feedback message (Correct/Wrong)
        if (!gamePanel.calculationMessage.isEmpty()) {
            g2.setFont(new Font("Courier New", Font.BOLD, 20));
            g2.setColor(Color.YELLOW);
            int feedbackX = boxX + (boxWidth - g2.getFontMetrics().stringWidth(gamePanel.calculationMessage)) / 2;
            g2.drawString(gamePanel.calculationMessage, feedbackX, boxY + 280);
        }
    }



    // Forward all mouse events to buttons
    @Override
    public void mouseMoved(MouseEvent e) {
        playButton.mouseMoved(e);
        pauseButton.mouseMoved(e);
        quitButton.mouseMoved(e);
        calculateButton.mouseMoved(e);
    }

    @Override
    public void mouseDragged(MouseEvent e) {}

    @Override
    public void mouseClicked(MouseEvent e) {
        playButton.mouseClicked(e);
        pauseButton.mouseClicked(e);
        quitButton.mouseClicked(e);
        calculateButton.mouseClicked(e);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        playButton.mousePressed(e);
        pauseButton.mousePressed(e);
        quitButton.mousePressed(e);
        calculateButton.mousePressed(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        playButton.mouseReleased(e);
        pauseButton.mouseReleased(e);
        quitButton.mouseReleased(e);
        calculateButton.mouseReleased(e);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        playButton.mouseEntered(e);
        pauseButton.mouseEntered(e);
        quitButton.mouseEntered(e);
        calculateButton.mouseEntered(e);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        playButton.mouseExited(e);
        pauseButton.mouseExited(e);
        quitButton.mouseExited(e);
        calculateButton.mouseExited(e);
    }
}