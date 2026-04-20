package Main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;

import javax.imageio.ImageIO;

public class Boomerang {

    public Player player;
    public int noOfBoomerangs;
    int boomSpriteCounter, boomSpriteNum = 1;
    int boomWorldX, boomWorldY, boomScreenX, boomScreenY;
    int boomDirection = 1;
    BufferedImage boom1, boom2;
    boolean boomActive;
    int distance = 0;

    public Boomerang(Player player) {
        this.player = player;
        try {
            this.boom1 = ImageIO.read(getClass().getResourceAsStream("/resources/boom1.png"));
            this.boom2 = ImageIO.read(getClass().getResourceAsStream("/resources/boom2.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        noOfBoomerangs = 50;
    }

    public void virusDamage(int i) {
        if (this.player.virus[i].virusScreenX > boomScreenX - 48 && this.player.virus[i].virusScreenX < boomScreenX
                && player.virus[i].virusActive) {
            this.player.virus[i].virusActive = false;
            boomActive = false;
            distance = 0;
            this.player.virus[i].virusWorldX = 480;
            this.player.playMusic(4);
        }
    }

    public void update(Graphics2D g2, int playWorX, int playWorY, int i) {


        if (boomActive) {
            boomWorldX = playWorX;
            boomWorldY = playWorY;

            boomScreenX = boomWorldX - (int) player.worldX + player.screenX;
            boomScreenY = boomWorldY - (int) player.worldY + player.screenY;

            if (noOfBoomerangs == 0) {
                return;
            }

            if (boomSpriteCounter > 60) {
                if (boomSpriteNum == 1)
                    boomSpriteNum = 2;
                else if (boomSpriteNum == 2)
                    boomSpriteNum = 1;

                boomSpriteCounter = 0;

                if (distance == 12) {
                    boomActive = false;
                    distance = 0;
                    boomWorldX = 0;
                    boomWorldY = 0;
                }
                else
                distance++;

            }

            BufferedImage image = null;
            if (boomSpriteNum == 1) {
                image = boom1;
            } else if (boomSpriteNum == 2) {
                image = boom2;
            }

            // if(player.imageUsed == player.left1 || player.imageUsed == player.left2)
            // boomDirection = -1;
            // else
            // boomDirection = 1;

            try {
                g2.drawImage(image, boomScreenX * boomDirection, boomScreenY, 20, 20, (ImageObserver) null);
            } catch (Exception e) {
                e.printStackTrace();
            }

            boomSpriteCounter++;

            virusDamage(i);
        }
    }

}
