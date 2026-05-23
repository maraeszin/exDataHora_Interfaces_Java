package model.services;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public interface AppointmentServices {

    Long calculateTimeUntilAppointment(LocalDateTime appointmentDate);

    DateTimeFormatter countryDateFormatter(String dateInText);

}
