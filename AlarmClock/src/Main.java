import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

// things to add:
// upload this project to github
// ability to control volume with either input at the start or during/before the alarm beeps
// add gui
// add comments
// add own stopwatch section
// add own timer section
// add option to select between predetermined list of songs to play
// add option to select own song (must be .wav file)
// add a main menu where you can select the functions of the alarm
// add a feature that lets you play the selected alarm sound when you press a certain button (secret input)

public class Main {
    public static void main(String[] args) {

        // JAVA ALARM CLOCK

        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;
        String filePath = "placeholder";

        while(alarmTime == null){
            try {
                System.out.print("Enter an alarm time (HH:MM:SS): ");
                if(scanner.hasNext()){}
                String inputTime = scanner.nextLine();

                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Alarm time: " + alarmTime);
            }
            catch(DateTimeParseException e){
                System.out.println("Invalid format. Please use HH:MM:SS");
            }
        }

        AlarmClock alarmClock = new AlarmClock(alarmTime, filePath, scanner);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();
    }
}
