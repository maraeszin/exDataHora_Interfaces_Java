package model.services;

import model.entities.Appointment;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;


public class BrazillianAppointment implements AppointmentServices {

    private Appointment appointment;

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public BrazillianAppointment() {
    }

    public BrazillianAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }

    @Override
    public Long calculateTimeUntilAppointment(LocalDateTime appointmentDate) {
        return LocalDateTime.now().until(appointmentDate, ChronoUnit.DAYS);
    }

    @Override
    public DateTimeFormatter countryDateFormatter(String dateInText) {
        return DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    }
}
