import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock implements Runnable{

    private final LocalTime alarmTime;
    private final String filePath;

    private final Scanner scanner;

    AlarmClock(LocalTime alarmTime, String filePath, Scanner scanner) {
        this.alarmTime = alarmTime;
        this.filePath = filePath;
        this.scanner = scanner;
    }

    @Override
    public void run() {


        while ( LocalTime.now().isBefore(alarmTime)){
            try {
                Thread.sleep(1000);

                LocalTime now = LocalTime.now();


                System.out.printf("\r%02d:%02d:%02d", now.getHour(), now.getMinute(), now.getSecond() );
            } catch (InterruptedException e) {
                System.out.println("Thread has been interrupted");
            }
        }

        System.out.println("\nAlarm noises");
        playSound(filePath);

    }
    private void playSound(String filePath){

        File audioFile = new File(filePath);

        try ( AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(audioFile)){
            Clip clip = AudioSystem.getClip();
            clip.open();
            clip.start();

            System.out.print("Press ENTER to stop the Alarm");
            scanner.nextLine();
            clip.stop();
            scanner.close();

        } catch (UnsupportedAudioFileException e) {
            System.out.println("File format is not supported");;
        } catch (LineUnavailableException e){
            System.out.println("Audio is not available");
        } catch (IOException e){
            System.out.println("Error reading the file");
        }

        


    }
}
