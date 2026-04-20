package Main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

public class Boss extends Entity {
    boolean attackThrown = false;

    public double maxHealth = 100;
    public double currentHealth = 100;
    public double oldHealth = 100;

    int screenX, screenY;
    int screX, screY;

    int spriteCounter, spriteNum, attackCounter;

    int bossDirection = 1;

    BufferedImage bossImage, b1, b2, b3, b4, attackImage;
    Player player;

    public Boss(Player player) {
        this.player = player;
        try {
            b1 = ImageIO.read(getClass().getResourceAsStream("/resources/b1.png"));
            b2 = ImageIO.read(getClass().getResourceAsStream("/resources/b2.png"));
            b3 = ImageIO.read(getClass().getResourceAsStream("/resources/b3.png"));
            b4 = ImageIO.read(getClass().getResourceAsStream("/resources/b4.png"));
            attackImage = ImageIO.read(getClass().getResourceAsStream("/resources/bAttack.png"));

            worldX = 16600;
            worldY = 1070;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Graphics2D g2) {
        this.screenX = (int) worldX - (int) player.worldX + 400;
        this.screenY = (int) worldY - (int) player.worldY;

        if (spriteCounter == 6) {
            spriteNum++;
            spriteCounter = 0;
            attackCounter++;
        }

        switch (spriteNum) {
            case 0:
                bossImage = b1;
                break;
            case 1:
                bossImage = b2;
                break;
            case 2:
                bossImage = b3;
                break;
            case 3:
                bossImage = b4;
                break;
            case 4:
                spriteNum = 0;
                bossImage = b1;
                break;
        }

        spriteCounter++;

        if (player.worldX > this.worldX)
            bossDirection = -1;
        else
            bossDirection = 1;

        g2.drawImage(bossImage, screenX, screenY, 90 * bossDirection, 200, null);

        screX = (int) this.worldX - (int) player.worldX + 400 - (attackCounter - 10) * 30 * bossDirection;
        screY = (int) this.worldY - (int) player.worldY;

        if (attackCounter > 10) {
            throwAttack(g2);
        }

        if (attackCounter >= 30) {
            attackCounter = 0;
        }

        checkdamage(screX, screY);

    }

    public void throwAttack(Graphics2D g2) {

        g2.drawImage(attackImage, screX, screY, 120 * bossDirection, 200, null);
        if(attackCounter == 11)
        this.player.playMusic(9);

    }

    public void checkdamage(int attaX, int attY) {
        if (player.screenX >= attaX - 48 && player.screenX <= attaX + 120)
            if (player.screenY > attY) {
                player.currentHealth -= 20;
                attackCounter = 0;
            }

        if (player.boomerang.boomScreenX > attaX && player.boomerang.boomScreenX < attaX + 10
                && player.boomerang.boomScreenY > attY) {
            player.boomerang.boomActive = false;
            player.boomerang.distance = 0;
            attackCounter = 0;
            player.boomerang.boomScreenX = 0;
            this.player.playMusic(7);
        }

        if (player.boomerang.boomScreenX > player.boss.screenX
                && player.boomerang.boomScreenX < player.boss.screenX + 10
                && player.boomerang.boomScreenY > player.boss.screenY) {
            if (player.boomerang.boomActive) {
                currentHealth -= 10;
                this.player.playMusic(2);
                player.boomerang.boomActive = false;
                System.out.println("Damage delivered");
            }
        }

         if(currentHealth <= 0){
            this.player.gamePanel.stateManager.set(GameState.MENU);
        }
    }

    public void drawHealthBar(Graphics2D g2) {

        int barWidth = 200;
        int barHeight = 20;
        int x = 550; // top-left x position
        int y = 20; // top-left y position

        // Background
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(x, y, barWidth, barHeight);

        // Health bar
        int healthWidth = (int) ((this.currentHealth / (double) this.maxHealth) * barWidth);
        g2.setColor(Color.PINK);
        g2.fillRect(x, y, healthWidth, barHeight);

        // Border
        g2.setColor(Color.BLACK);
        g2.drawRect(x, y, barWidth, barHeight);

        if (oldHealth > currentHealth)
            this.player.playMusic(2);

        oldHealth = currentHealth;

    }

}
