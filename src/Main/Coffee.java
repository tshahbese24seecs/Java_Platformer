package Main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

public class Coffee {
    boolean coffeActive = true;
    Player player;
    int cofWorldX, cofWorldY, cofScreenY, cofScreenX;
    BufferedImage coffeeImage;

    public Coffee(Player player, int x, int y) {
        this.player = player;
        cofWorldX = x;
        cofWorldY = y;

        try {
            coffeeImage = ImageIO.read(getClass().getResourceAsStream("/resources/coffee.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void pickCoffee(Graphics2D g2) {
        if (coffeActive) {
            cofScreenX = cofWorldX - (int) this.player.worldX + 400;
            cofScreenY = cofWorldY - (int) this.player.worldY;
            g2.drawImage(coffeeImage, cofScreenX, cofScreenY, 36, 36, null);

            if (player.screenX > cofScreenX-24 && player.screenX < cofScreenX + 24 && player.screenY < cofScreenY + 24) {
                coffeActive = false;
                player.playMusic(6);
                player.moveSpeed *= 2;
            }
        }
    }
}
