package Main;

import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {
   Clip clip;
   URL[] soundURL = new URL[30];

   public Sound() {
      this.soundURL[0] = this.getClass().getResource("/resources/Finalized_intro2.wav");
      this.soundURL[1] = this.getClass().getResource("/resources/jump.wav");
      this.soundURL[2] = this.getClass().getResource("/resources/damage.wav");
      this.soundURL[3] = this.getClass().getResource("/resources/boomerang.wav");
      this.soundURL[4] = this.getClass().getResource("/resources/virusDead.wav");
      this.soundURL[5] = this.getClass().getResource("/resources/glitch.wav");
      this.soundURL[6] = this.getClass().getResource("/resources/powerup.wav");
      this.soundURL[7] = this.getClass().getResource("/resources/clash.wav");
      this.soundURL[8] = this.getClass().getResource("/resources/portal.wav");
      this.soundURL[9] = this.getClass().getResource("/resources/girlLaugh.wav");

   }

   public void setFile(int i) {
      try {
         AudioInputStream ais = AudioSystem.getAudioInputStream(this.soundURL[i]);
         this.clip = AudioSystem.getClip();
         this.clip.open(ais);
      } catch (Exception e) {
         e.printStackTrace();
      }

   }

   public void play() {
      this.clip.start();
   }

   public void loop() {
      this.clip.loop(-1);
   }

   public void stop() {
      this.clip.stop();
   }
}
