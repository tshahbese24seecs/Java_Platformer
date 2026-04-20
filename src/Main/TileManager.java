package Main;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {
    Main gp;
    public Tile[] tile;
    public int[][] mapTileNum;
    BufferedImage bgImage;

    public TileManager(Main gp) {
        this.gp = gp;
        this.tile = new Tile[10];
        this.mapTileNum = new int[349][16];
        try {
            bgImage = ImageIO.read(getClass().getResourceAsStream("/resources/bgImage2.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        this.getTileImage();
            this.loadMap("/resources/parkour_map.txt");
    }

    public void getTileImage() {
        try {
            this.tile[0] = new Tile();
            this.tile[0].image = ImageIO.read(this.getClass().getResourceAsStream("/resources/air.png"));
            this.tile[1] = new Tile();
            this.tile[1].image = ImageIO.read(this.getClass().getResourceAsStream("/resources/ground.jpg"));
            this.tile[1].collision = true;
            this.tile[2] = new Tile();
            this.tile[2].image = ImageIO.read(this.getClass().getResourceAsStream("/resources/grass.png"));
            this.tile[2].collision = true;
            this.tile[3] = new Tile();
            this.tile[3].image = ImageIO.read(this.getClass().getResourceAsStream("/resources/Portal 1t.png"));
            this.tile[3].collision = false;
            this.tile[4] = new Tile();
            this.tile[4].image = ImageIO.read(this.getClass().getResourceAsStream("/resources/Portal 2t.png"));
            this.tile[4].collision = false;
        } catch (IOException var2) {
            var2.printStackTrace();
        }

    }

    public void loadMap(String filePath) {
        try {
            InputStream is = this.getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            int col = 0;
            int row = 0;

            while (col < 349 && row < 16) {

                String line = br.readLine();

                while (true) {
                    if (col >= 349) {
                        if (col == 349) {
                            col = 0;
                            ++row;
                        }
                        break;
                    }

                    String[] numbers = line.split(" ");
                    int num = Integer.parseInt(numbers[col]);
                    this.mapTileNum[col][row] = num;
                    ++col;
                }
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void draw(Graphics2D g2) {
        int worldCol = 0;
        int worldRow = 0;

        g2.drawImage(bgImage, 0, 0, 800, 800, (ImageObserver) null);

        while (true) {

            if (worldRow >= 16) {
                break;
            }

            int tileNum = this.mapTileNum[worldCol][worldRow];
            int worldX = worldCol * 48;
            int worldY = worldRow * 48;
            int screenX = (int) (worldX - this.gp.player.worldX + this.gp.player.screenX);
            int screenY = (int) (worldY - this.gp.player.worldY + this.gp.player.screenY);
            if (worldX + 48 > this.gp.player.worldX - this.gp.player.screenX) {
                if (worldX - 48 < this.gp.player.worldX + this.gp.player.screenX) {
                    if (worldY + 48 > this.gp.player.worldY - this.gp.player.screenY) {
                        if (worldY - 48 < this.gp.player.worldY + this.gp.player.screenY) {
                            if (tileNum != 0 && tileNum!= 2) {
                                BufferedImage img = this.tile[tileNum].image;
                                g2.drawImage(img, screenX, screenY, 48, 48, (ImageObserver) null);
                            }
                            if(tileNum == 2){
                                BufferedImage img = this.tile[tileNum].image;
                                g2.drawImage(img, screenX, screenY - 10, 48, 60, (ImageObserver) null);
                            }
                        }
                    }
                }
            }

            ++worldCol;
            if (worldCol == 349) {
                worldCol = 0;
                ++worldRow;
            }
        }

    }
}