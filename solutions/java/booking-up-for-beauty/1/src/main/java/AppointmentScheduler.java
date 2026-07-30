import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class AppointmentScheduler {
    
    public LocalDateTime schedule(String appointmentDateDescription) {
        
        DateTimeFormatter parser = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
        LocalDateTime date = LocalDateTime.parse( appointmentDateDescription , parser );

        return date;
    }

    public boolean hasPassed(LocalDateTime appointmentDate) {
        DateTimeFormatter formatting = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS");
        LocalDateTime rightMeow = LocalDateTime.now();
        
        boolean late = appointmentDate.isBefore(rightMeow);
        return late;
    }

    public boolean isAfternoonAppointment(LocalDateTime appointmentDate) {
        boolean isAfternoon =  appointmentDate.getHour() >= 12 && appointmentDate.getHour() < 18 ? true : false;
        return isAfternoon;
    }

    public String getDescription(LocalDateTime appointmentDate) {      
  
        DateTimeFormatter printPattern = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy, 'at' h:mm");
        String dateTimeFormatted = appointmentDate.format(printPattern);
        
        System.out.println("AppointMent "  + dateTimeFormatted );  
        String timeOfDay =  isAfternoonAppointment(appointmentDate) ? "PM" :  "AM";
        
        return "You have an appointment on " + dateTimeFormatted +  " " + timeOfDay + ".";
    }

    public LocalDate getAnniversaryDate() {
        LocalDate rightMeow = LocalDate.now();   
        return LocalDate.of(rightMeow.getYear(),9,15);
    }
}
