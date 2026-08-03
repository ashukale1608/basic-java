import java.time.LocalDateTime;

import java.time.format.DateTimeFormatter;


public class Formater{
    public static void main(String a[]){
        LocalDateTime  dateTime = LocalDateTime.now();
        DateTimeFormatter dateTimeInFormat = DateTimeFormatter.ofPattern("dd - mm - yyyy : hh - mm - ss");
        String format = dateTimeInFormat.format(dateTime);
        System.out.println(format);  
    }
}