package Main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

public class Virus {

    BufferedImage virusImage;
    double virusScreenX;
    int virusScreenY;
    double virusWorldX;
    int virusWorldY;
    boolean virusActive;
    Player player;

    public Virus(Player player, int x) {
        try {
            virusImage = ImageIO.read(getClass().getResourceAsStream("/resources/virus.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        this.player = player;
        virusWorldX = x;
        virusWorldY = 1222;
        virusActive = false;
    }

    public void playerDamage(){
        if(virusScreenX > this.player.screenX - 10 && virusScreenX < this.player.screenX + 38 && player.screenY > virusScreenY - 45){
            this.player.currentHealth -= 1;
        }
    }

    public void update(Graphics2D g2) {
        if (virusWorldX - player.worldX > 48 && virusWorldX - player.worldX < 200) {
            virusActive = true;
        }

        virusScreenX = virusWorldX - this.player.worldX + 400;
        virusScreenY = virusWorldY - (int)this.player.worldY;

        if (virusActive) {
          
            System.out.println(player.worldX);
            if (virusWorldX > player.worldX) {
                virusWorldX -= 2;
            } else
                virusWorldX += 2;
          
            g2.drawImage(virusImage, (int)virusScreenX, virusScreenY, 48, 48, null);  
            

            if(this.player.screenY <  virusScreenY - 10 && this.player.screenY >  virusScreenY - 50 && (this.player.screenX > virusScreenX-48 && this.player.screenX < virusScreenX + 48)){
                this.player.playMusic(4);
                virusActive = false;
                virusWorldX = 0;
            }

            playerDamage();
        }
    }

}
