package Main;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.IOException;

public class Player extends Entity implements KeyListener {

    private static final int TILE_SIZE = 48;
    public Main gamePanel;
    public int screenX;
    public final int screenY;
    private final double gravity = 1200; // Pixels per second²
    private final double jumpForce = -600;
    public double moveSpeed = 200;

    private boolean isGrounded = false;
    public boolean leftKeyPressed = false;
    public boolean rightKeyPressed = false;
    public boolean upKeyPressed = false;
    public boolean spacePressed = false;
    public boolean bPressed;
    public boolean pausePressed = false;

    boolean boomThrown = false;

    public double maxHealth = 100;
    public double currentHealth = 100;
    public double oldHealth = 100;

    BufferedImage bgImage;

    Sound sound;
    Boomerang boomerang;
    int boomDirection = 1;
    Virus[] virus;
    int boomX, boomY;
    Glitch glitch;
    Coffee coffee;
    Board boards[];
    Portal portal;
    boolean bossFight = false;
    boolean worldboss = true;
    Boss boss;

    public Player(Main gamePanel) {
        this.gamePanel = gamePanel;
        this.solidArea = new Rectangle(0, 0, 40, 48);
        this.boomerang = new Boomerang(this);
        virus = new Virus[7];
        this.virus[0] = new Virus(this, 2500);
        this.virus[1] = new Virus(this, 2900);
        this.virus[2] = new Virus(this, 3500);
        this.virus[3] = new Virus(this, 3900);
        this.virus[4] = new Virus(this, 4400);
        this.virus[5] = new Virus(this, 4800);
        this.virus[6] = new Virus(this, 5200);
        this.glitch = new Glitch(this, 4800);
        this.coffee = new Coffee(this, 2200, 1300);
        boards = new Board[10];
        boards[0] = new Board(830, 1170, "grassBoard", this);
        boards[1] = new Board(4750, 1170, "glitchBoard", this);
        boards[2] = new Board(2200, 1125, "virusBoard", this);
        this.portal = new Portal(this);
        this.boss = new Boss(this);

        this.screenX = 800 / 2;
        this.screenY = 600 - 50;

        this.sound = new Sound();
        sound.setFile(0);
        this.playMusic2(0);

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues() {
        this.worldX = 800 / 2;
        this.worldY = 400; // ✅ Start above the ground
    }

    public void getPlayerImage() {
        try {
            this.up1 = ImageIO.read(getClass().getResourceAsStream("/resources/banda.png"));
            this.up2 = ImageIO.read(getClass().getResourceAsStream("/resources/banda2.png"));
            this.down1 = up1;
            this.down2 = up2;
            this.left1 = up1;
            this.left2 = up2;
            this.right1 = up1;
            this.right2 = up2;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update(double deltaTime) {

        glitch.checkForGlitch();

        // -------- Horizontal Movement --------
        double moveAmount = moveSpeed * deltaTime;
        double nextX = worldX;

        collisionOn = false;

        if (rightKeyPressed) {
            direction = "right";
            nextX += moveAmount;
        } else if (leftKeyPressed) {
            direction = "left";
            nextX -= moveAmount;
        }

        // Simulate horizontal collision
        gamePanel.cChecker.checkTileAt(this, nextX, worldY);
        if (!collisionOn) {
            worldX = nextX;
        }

        // -------- Gravity & Vertical Movement --------
        velocityY += gravity * deltaTime;
        double nextY = worldY + (velocityY * deltaTime);

        collisionOn = false;
        gamePanel.cChecker.checkTileAt(this, worldX, nextY); // Use updated worldX
        int checker = gamePanel.cChecker.checkTileAt(this, worldX, nextY); // Use updated worldX

        if (checker == 2) {
            currentHealth -= 0.1;
        } else if (checker == 3) {
            this.portal.checkportal();
        }

        if (collisionOn) {
            if (velocityY > 0) { // Falling
                int tileRow = (int) Math.ceil((worldY + solidArea.y + solidArea.height) / TILE_SIZE);
                worldY = tileRow * TILE_SIZE - solidArea.y - solidArea.height - 0.01;
                isGrounded = true;
                velocityY = 0;

            } else if (velocityY < 0) { // Jumping
                int tileRow = (int) ((worldY + solidArea.y) / TILE_SIZE);
                worldY = (tileRow) * TILE_SIZE - solidArea.y + 0.01;
            }
            velocityY = 0;
        } else {
            worldY = nextY;
            isGrounded = false;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_SPACE:
                spacePressed = true;
                break;
            case KeyEvent.VK_B:
                bPressed = true;
                break;
            case KeyEvent.VK_A:
                leftKeyPressed = true;
                break;
            case KeyEvent.VK_D:
                rightKeyPressed = true;
                break;
            case KeyEvent.VK_P:
                pausePressed = true;
                if (gamePanel.stateManager.get() == GameState.GAME && pausePressed)
                    gamePanel.stateManager.set(GameState.PAUSE);
                break;
            case KeyEvent.VK_W:
                if (isGrounded) {
                    velocityY = jumpForce;
                    isGrounded = false;
                    this.playMusic(1);
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_A:
                leftKeyPressed = false;
                break;
            case KeyEvent.VK_D:
                rightKeyPressed = false;
                break;
            case KeyEvent.VK_W:
                upKeyPressed = false;
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public void draw(Graphics2D g2, int cameraX, int cameraY) {

        g2.drawImage(bgImage, 0, 0, 800, 400, null);

        imageUsed = null;
        ++this.spriteCounter;

        if (this.spriteCounter > 24) {
            if (this.spriteNum == 1)
                this.spriteNum = 2;
            else if (this.spriteNum == 2)
                this.spriteNum = 1;

            this.spriteCounter = 0;

        }

        if (this.spriteNum == 1) {
            switch (direction) {
                case "left":
                    imageUsed = left1;
                    break;
                case "right":
                    imageUsed = right1;
                    break;
                case "up":
                    imageUsed = up1;
                    break;
                case "down":
                    imageUsed = down1;
                    break;
                default:
                    imageUsed = down1;
            }

        } else if (this.spriteNum == 2) {
            switch (direction) {
                case "left":
                    imageUsed = left2;
                    break;
                case "right":
                    imageUsed = right2;
                    break;
                case "up":
                    imageUsed = up2;
                    break;
                case "down":
                    imageUsed = down2;
                    break;
                default:
                    imageUsed = down1;
            }

        }

        if ((spacePressed || bPressed) && this.boomerang.noOfBoomerangs > 1) {
            this.playMusic(3);
            this.boomerang.noOfBoomerangs--;
            this.boomerang.boomActive = true;
            this.boomerang.distance = 0;
            boomX = (int) worldX;
            boomY = (int) worldY;
            for (int i = 0; i < virus.length; i++) {
                boomerang.update(g2, boomX, boomY, i);
                boomThrown = true;
            }
        }

        if (spacePressed) {
            boomDirection = 1;
            spacePressed = false;
        }

        if (bPressed) {
            boomDirection = -1;
            bPressed = false;
        }

        if (boomThrown) {
            boomX += 5 * boomDirection;
            for (int i = 0; i < virus.length; i++) {
                boomerang.update(g2, boomX, boomY, i);
            }
        }

        for (int i = 0; i < virus.length; i++) {
            virus[i].update(g2);
        }

        coffee.pickCoffee(g2);

        for (int i = 0; i < 3; i++) {
            this.boards[i].loadBoard(g2);
        }

        g2.drawImage(imageUsed, screenX, screenY, 48, 48, (ImageObserver) null);

        g2.setColor(Color.BLACK); // Set text color
        g2.setFont(new Font("Arial", Font.PLAIN, 14)); // Set text font and size

        drawHealthBar(g2);
        g2.drawString("x " + (int) currentHealth, 100, 35); // Draw text to the right of the icon

        if (this.worldX > 332 * 48) {
            boss.update(g2);
            boss.drawHealthBar(g2);
            g2.drawString("x " + boss.currentHealth, 625, 35);
        }

        g2.setColor(Color.WHITE);
        g2.fillRoundRect(400,20, 20, 20, 10, 10);
        g2.drawImage(this.boomerang.boom1, 400, 20, 20, 20, (ImageObserver) null);
        g2.drawString("x " + boomerang.noOfBoomerangs, 425, 35); // Draw text to the right of the icon

        if(currentHealth <= 0){
            gamePanel.stateManager.set(GameState.MENU);
            this.currentHealth = 100;
            this.worldX = 400;
            this.worldY = 400;
            this.boss.currentHealth = 100;
            System.out.println("You lost!");
        }

    }

    public int getWorldX() {
        return (int) worldX;
    }

    public int getWorldY() {
        return (int) worldY;
    }

    public int getScreenX() {
        return screenX;
    }

    public int getScreenY() {
        return screenY;
    }

    public void playMusic2(int i) {
        this.sound.setFile(i);
        this.sound.play();
        this.sound.loop();
    }

    public void playMusic(int i) {
        this.sound.setFile(i);
        this.sound.play();
    }

    public void drawHealthBar(Graphics2D g2) {

        int barWidth = 200;
        int barHeight = 20;
        int x = 20; // top-left x position
        int y = 20; // top-left y position

        // Background
        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(x, y, barWidth, barHeight);

        // Health bar
        int healthWidth = (int) ((this.currentHealth / (double) this.maxHealth) * barWidth);
        g2.setColor(Color.RED);
        g2.fillRect(x, y, healthWidth, barHeight);

        // Border
        g2.setColor(Color.BLACK);
        g2.drawRect(x, y, barWidth, barHeight);

        if (oldHealth > currentHealth)
            this.playMusic(2);

        oldHealth = currentHealth;

    }

    public void takeDamage(int amount) {
        currentHealth -= amount;
        if (currentHealth < 0)
            currentHealth = 0;
    }

    public void heal(int amount) {
        currentHealth += amount;
        if (currentHealth > maxHealth)
            currentHealth = maxHealth;
    }
}
