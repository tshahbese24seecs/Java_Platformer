package Main;

public class Portal {

    Player player;

    public Portal(Player player) {
        this.player = player;
    }

    public void checkportal() {
        this.player.worldX = 333 * 48;
        this.player.worldY = 2 * 48;
        this.player.bossFight = true;
        // this.player.screenX = 100;
        this.player.playMusic(8);
    }
}
