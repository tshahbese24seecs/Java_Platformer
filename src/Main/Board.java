package Main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

public class Board {
    int boardWorldX, boardWorldY, boardScreenX, boardScreenY;
    BufferedImage boardImage;
    Player player;

    public Board(int x, int y, String name, Player player) {
        try {
            switch (name) {
                case "grassBoard":
                    boardImage = ImageIO.read(getClass().getResourceAsStream("/resources/grassBoard.png"));
                    break;
                case "glitchBoard":
                    boardImage = ImageIO.read(getClass().getResourceAsStream("/resources/glitchBoard.png"));
                    break;
                case "virusBoard":
                    boardImage = ImageIO.read(getClass().getResourceAsStream("/resources/virusBoard.png"));
                    break;

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        boardWorldX = x;
        boardWorldY = y;
        this.player = player;

    }

    public void loadBoard(Graphics2D g2) {

        boardScreenX = boardWorldX - (int) this.player.worldX + 400;
        boardScreenY = boardWorldY - (int) this.player.worldY;
        g2.drawImage(boardImage, boardScreenX, boardScreenY, 120, 90, null);
    }
}