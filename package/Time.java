import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Time{
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        System.out.println("Today date is : " + date); 

        LocalTime time = LocalTime.now();
        System.out.println("now time is : " + time);

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("Today date and now time is : " + dateTime);

        DateTimeFormatter format = DateTimeFormatter.ofPattern("  dd:mm:yyyy  hh:mm:ss");
        String formatDateTime = format.format(dateTime);
        System.out.println("Date and Time is dd:mm:yyyy  hh:mm:ss in this format : " + formatDateTime);


        
    }
}