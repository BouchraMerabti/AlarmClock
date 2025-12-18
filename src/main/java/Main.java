import java.time.DateTimeException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarm = null;
        String filePath = "/Users/bouchra/AlarmClock/target/generated-sources/Cooked - The Grey Room _ Golden Palms.wav";

        while (alarm == null){
            try {

                System.out.print("Enter an alarm time (HH:MM:SS) :");
                String inputTime = scanner.nextLine();


                alarm = LocalTime.parse(inputTime, dateTimeFormatter);

                System.out.println("Alarm set for : " + alarm);
            } catch (DateTimeException e){
                System.out.println("Invalid format please use HH:MM:SS");
            }

        }

        AlarmClock alarmClock = new AlarmClock(alarm, filePath, scanner);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();








    }
}
