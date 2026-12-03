import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class program10 {
    public static void main(String[] args) {
        LocalTime time = LocalTime.now();
        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println(time.format(format));
    }
}
