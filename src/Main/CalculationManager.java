package Main;

import java.util.Random;

public class CalculationManager {

    private final Main gamePanel;
    public int num1, num2;

    public CalculationManager(Main game) {
        this.gamePanel = game;
        generateQuestion();
    }

    public void generateQuestion() {
        Random rand = new Random();
        num1 = rand.nextInt(90) + 10; // 10 to 99
        num2 = rand.nextInt(90) + 10;
        gamePanel.userAnswerInput = "";
        gamePanel.calculationMessage = "";
    }

    public void handleKeyPress(int keyCode) {
        if (keyCode == java.awt.event.KeyEvent.VK_ENTER) {
            checkAnswer();
        } else if (keyCode >= java.awt.event.KeyEvent.VK_0 && keyCode <= java.awt.event.KeyEvent.VK_9) {
            gamePanel.userAnswerInput += keyCode - java.awt.event.KeyEvent.VK_0;
        } else if (keyCode == java.awt.event.KeyEvent.VK_BACK_SPACE && gamePanel.userAnswerInput.length() > 0) {
            gamePanel.userAnswerInput = gamePanel.userAnswerInput.substring(0,gamePanel.userAnswerInput.length() - 1);
        }
    }

    private void checkAnswer() {
        try {
            int entered = Integer.parseInt(gamePanel.userAnswerInput.trim());
            int correct = num1 * num2;

            if (entered == correct) {
                gamePanel.calculationMessage = "Correct! +3 Boomerangs!";
                gamePanel.player.boomerang.noOfBoomerangs += 5;
                gamePanel.stateManager.set(GameState.PAUSE);
            } else {
                gamePanel.calculationMessage = "Wrong! Try again.";
            }

        } catch (NumberFormatException ex) {
            gamePanel.calculationMessage = "Invalid input!";
        }

        gamePanel.userAnswerInput = "";
    }
}