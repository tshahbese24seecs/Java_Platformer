package Main;

import java.awt.*;

public class CollisionChecker {
   Main gp;
   TileManager tileM;
   private static final int TILE_SIZE = 48;
   public static final int NO_COLLISION = -1;

   public CollisionChecker(Main gp, TileManager tileM) {
      this.gp = gp;
      this.tileM = tileM;
   }

   public int checkTileAt(Entity entity, double testX, double testY) {
      int leftWorldX = (int) (testX + entity.solidArea.x);
      int rightWorldX = (int) (testX + entity.solidArea.x + entity.solidArea.width);
      int topWorldY = (int) (testY + entity.solidArea.y) + 5;
      int bottomWorldY = (int) (testY + entity.solidArea.y + entity.solidArea.height);

      int leftCol = leftWorldX / TILE_SIZE;
      int rightCol = rightWorldX / TILE_SIZE;
      int topRow = topWorldY / TILE_SIZE;
      int bottomRow = bottomWorldY / TILE_SIZE;

      try {
         int tileNum1 = gp.tileM.mapTileNum[leftCol][topRow];
         int tileNum2 = gp.tileM.mapTileNum[rightCol][topRow];
         int tileNum3 = gp.tileM.mapTileNum[leftCol][bottomRow];
         int tileNum4 = gp.tileM.mapTileNum[rightCol][bottomRow];

         if (gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision ||
               gp.tileM.tile[tileNum3].collision || gp.tileM.tile[tileNum4].collision) {
            entity.collisionOn = true;
         }
      } catch (Exception e) {
         // Out of bounds? Treat as solid.
         entity.collisionOn = true;
      }

      try {
         return gp.tileM.mapTileNum[rightCol][bottomRow];
      } catch (Exception e) {
         return 0;
      }
   }

}