package Main;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public abstract class Entity {
    public double worldX;
    public double worldY;
    public double speed;
    public double velocityY = 0;

    public BufferedImage up1, up2;
    public BufferedImage down1, down2;
    public BufferedImage left1, left2;
    public BufferedImage right1, right2;

    public String direction = "down";
    public int spriteCounter = 0;
    public int spriteNum = 1;
    public BufferedImage imageUsed;


    public Rectangle solidArea;
    public int solidAreaDefaultX;
    public int solidAreaDefaultY;
    public boolean collisionOn = false;

    public Entity() {}
}
