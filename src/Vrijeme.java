import java.time.LocalDateTime;

public class Vrijeme {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();

        System.out.println("Day: " + dt.getDayOfMonth());
        System.out.printf("Month: %s (%d)%n", dt.getMonth(), dt.getMonthValue());
        System.out.println("Hour: " + dt.getHour());
        System.out.println("Current time: " + dt);
    }
}
