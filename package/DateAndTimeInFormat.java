import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateAndTimeInFormat {
    public static void main(String a[]){
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter dateTimeInFormat = DateTimeFormatter.ofPattern("hh / mm / ss ; dd / mm / yyyy");
        String format = dateTimeInFormat.format(dateTime);
        System.out.println(format);
    }
    
}
