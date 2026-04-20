package Main;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Glitch {
    Player player;
    int glitchWorldX;
    int step = 0;

    public Glitch(Player player, int glitchWorldX) {
        this.player = player;
        this.glitchWorldX = glitchWorldX;
    }

    public void checkForGlitch() {
        if (player.worldX < glitchWorldX + 20 && player.worldX > glitchWorldX - 10) {
            player.playMusic(5); // Play sound once

            Timer timer = new Timer(250, null); // Delay of 250ms between each move

            timer.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    switch (step) {
                        case 0:{
                            player.worldX += 150;
                            player.worldY -= 100;
                            player.currentHealth -= 6;
                            break;
                        }
                        case 1: {
                            player.worldX -= 100;
                            break;
                        }
                        case 2: {
                            player.worldX += 200;
                            break;
                        }
                        case 3: {
                            player.worldX -= 90;
                            break;
                        }
                    }

                    player.gamePanel.repaint(); // Force redraw
                    step++;

                    if (step >= 4) {
                        ((Timer) e.getSource()).stop(); // Stop the timer
                        step = 0;
                        player.worldX -= 160;
                        // player.worldY += 400;
                        player.gamePanel.repaint(); // Force redraw

                    }
                }
            });

            timer.start();
        }
    }
}
