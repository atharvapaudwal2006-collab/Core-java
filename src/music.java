import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class music {
    static void main(String[] args) {
        String filepath="src\\Shape of You - Ed Sheeran_wave.wav";
        File file=new File(filepath);
        try(AudioInputStream audostream= AudioSystem.getAudioInputStream(file);
            Scanner sc=new Scanner(System.in);)
        {
          Clip clip= AudioSystem.getClip();
          clip.open(audostream);

          String response="";
          while(!response.equals("Q")){
              System.out.println("P for play");
              System.out.println("R for reset");
              System.out.println("S for stop");
              System.out.println("Q for quite");
              System.out.println("enter your response ");
              response=sc.next().toUpperCase();
              switch (response){
                  case "P"->clip.start();
                  case "S"->clip.stop();
                  case "R"->clip.setMicrosecondPosition(0);
                  case "Q"->clip.close();
              }

          }
         }
        catch(LineUnavailableException e){
            System.out.println("audio not supported");
        }
        catch(FileNotFoundException e){
     ;       System.out.println("could not locate the file");
        }
        catch(IOException e){
            System.out.println("something went wrong");
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("audio file not supported ");
        }
    }
}
